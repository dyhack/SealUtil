package cn.localhost01.seal.watermark;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 水印工具类
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkUtil {
    
    /**
     * 在图片上添加文字水印
     * @param sourceImage 源图片
     * @param config 水印配置
     * @return 添加水印后的图片
     */
    public static BufferedImage addTextWatermark(BufferedImage sourceImage, WatermarkConfiguration config) {
        if (sourceImage == null || config == null) {
            return sourceImage;
        }
        
        int width = sourceImage.getWidth();
        int height = sourceImage.getHeight();
        
        // 创建新的图片缓冲区
        BufferedImage watermarkedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = watermarkedImage.createGraphics();
        
        // 设置抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        // 绘制原图
        g2d.drawImage(sourceImage, 0, 0, null);
        
        // 设置透明度
        AlphaComposite alphaComposite = AlphaComposite.getInstance(
                AlphaComposite.SRC_OVER, config.getOpacity());
        g2d.setComposite(alphaComposite);
        
        // 设置字体
        int fontStyle = config.isBold() ? Font.BOLD : Font.PLAIN;
        Font font = new Font(config.getFontFamily(), fontStyle, config.getFontSize());
        g2d.setFont(font);
        g2d.setColor(config.getColor());
        
        // 计算文字尺寸
        FontRenderContext frc = g2d.getFontRenderContext();
        Rectangle2D textBounds = font.getStringBounds(config.getText(), frc);
        int textWidth = (int) textBounds.getWidth();
        int textHeight = (int) textBounds.getHeight();
        
        // 根据位置模式绘制水印
        switch (config.getPosition()) {
            case TILE:
                drawTiledWatermark(g2d, config, width, height, textWidth, textHeight);
                break;
            case TOP_LEFT:
                drawSingleWatermark(g2d, config, config.getMarginX(), config.getMarginY() + textHeight);
                break;
            case TOP_RIGHT:
                drawSingleWatermark(g2d, config, width - textWidth - config.getMarginX(), config.getMarginY() + textHeight);
                break;
            case BOTTOM_LEFT:
                drawSingleWatermark(g2d, config, config.getMarginX(), height - config.getMarginY());
                break;
            case BOTTOM_RIGHT:
                drawSingleWatermark(g2d, config, width - textWidth - config.getMarginX(), height - config.getMarginY());
                break;
            case CENTER:
                drawSingleWatermark(g2d, config, (width - textWidth) / 2, (height + textHeight) / 2);
                break;
            case TOP_CENTER:
                drawSingleWatermark(g2d, config, (width - textWidth) / 2, config.getMarginY() + textHeight);
                break;
            case BOTTOM_CENTER:
                drawSingleWatermark(g2d, config, (width - textWidth) / 2, height - config.getMarginY());
                break;
        }
        
        g2d.dispose();
        return watermarkedImage;
    }
    
    /**
     * 在图片上添加图片水印
     * @param sourceImage 源图片
     * @param watermarkImage 水印图片
     * @param config 水印配置
     * @return 添加水印后的图片
     */
    public static BufferedImage addImageWatermark(BufferedImage sourceImage, 
                                                   BufferedImage watermarkImage, 
                                                   WatermarkConfiguration config) {
        if (sourceImage == null || watermarkImage == null || config == null) {
            return sourceImage;
        }
        
        int width = sourceImage.getWidth();
        int height = sourceImage.getHeight();
        
        // 缩放水印图片
        int watermarkWidth = (int) (watermarkImage.getWidth() * config.getImageScale());
        int watermarkHeight = (int) (watermarkImage.getHeight() * config.getImageScale());
        
        BufferedImage scaledWatermark = new BufferedImage(watermarkWidth, watermarkHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D scaleG2d = scaledWatermark.createGraphics();
        scaleG2d.drawImage(watermarkImage, 0, 0, watermarkWidth, watermarkHeight, null);
        scaleG2d.dispose();
        
        // 创建新的图片缓冲区
        BufferedImage watermarkedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = watermarkedImage.createGraphics();
        
        // 设置抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 绘制原图
        g2d.drawImage(sourceImage, 0, 0, null);
        
        // 设置透明度
        AlphaComposite alphaComposite = AlphaComposite.getInstance(
                AlphaComposite.SRC_OVER, config.getOpacity());
        g2d.setComposite(alphaComposite);
        
        // 根据位置模式绘制水印
        switch (config.getPosition()) {
            case TILE:
                for (int y = 0; y < height; y += watermarkHeight + config.getVerticalGap()) {
                    for (int x = 0; x < width; x += watermarkWidth + config.getHorizontalGap()) {
                        g2d.drawImage(scaledWatermark, x, y, null);
                    }
                }
                break;
            case TOP_LEFT:
                g2d.drawImage(scaledWatermark, config.getMarginX(), config.getMarginY(), null);
                break;
            case TOP_RIGHT:
                g2d.drawImage(scaledWatermark, width - watermarkWidth - config.getMarginX(), config.getMarginY(), null);
                break;
            case BOTTOM_LEFT:
                g2d.drawImage(scaledWatermark, config.getMarginX(), height - watermarkHeight - config.getMarginY(), null);
                break;
            case BOTTOM_RIGHT:
                g2d.drawImage(scaledWatermark, width - watermarkWidth - config.getMarginX(), 
                        height - watermarkHeight - config.getMarginY(), null);
                break;
            case CENTER:
                g2d.drawImage(scaledWatermark, (width - watermarkWidth) / 2, (height - watermarkHeight) / 2, null);
                break;
            case TOP_CENTER:
                g2d.drawImage(scaledWatermark, (width - watermarkWidth) / 2, config.getMarginY(), null);
                break;
            case BOTTOM_CENTER:
                g2d.drawImage(scaledWatermark, (width - watermarkWidth) / 2, 
                        height - watermarkHeight - config.getMarginY(), null);
                break;
        }
        
        g2d.dispose();
        return watermarkedImage;
    }
    
    /**
     * 绘制平铺水印
     */
    private static void drawTiledWatermark(Graphics2D g2d, WatermarkConfiguration config,
                                           int width, int height, int textWidth, int textHeight) {
        // 计算需要绘制的行数和列数
        int cols = (int) Math.ceil((double) width / (textWidth + config.getHorizontalGap())) + 1;
        int rows = (int) Math.ceil((double) height / (textHeight + config.getVerticalGap())) + 1;
        
        // 预计算旋转角度
        double rotationRad = Math.toRadians(config.getRotation());
        
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x = col * (textWidth + config.getHorizontalGap());
                int y = row * (textHeight + config.getVerticalGap());
                
                // 添加偏移使水印交错排列
                if (row % 2 == 1) {
                    x += (textWidth + config.getHorizontalGap()) / 2;
                }
                
                drawRotatedText(g2d, config.getText(), x, y + textHeight, rotationRad);
            }
        }
    }
    
    /**
     * 绘制单个水印
     */
    private static void drawSingleWatermark(Graphics2D g2d, WatermarkConfiguration config, int x, int y) {
        double rotationRad = Math.toRadians(config.getRotation());
        drawRotatedText(g2d, config.getText(), x, y, rotationRad);
    }
    
    /**
     * 绘制旋转文字
     */
    private static void drawRotatedText(Graphics2D g2d, String text, int x, int y, double rotation) {
        AffineTransform originalTransform = g2d.getTransform();
        
        // 应用旋转变换
        AffineTransform transform = new AffineTransform();
        transform.rotate(rotation, x, y);
        g2d.setTransform(transform);
        
        // 绘制文字
        g2d.drawString(text, x, y);
        
        // 恢复原始变换
        g2d.setTransform(originalTransform);
    }
    
    /**
     * 创建纯水印图片（透明背景）
     * @param config 水印配置
     * @param width 图片宽度
     * @param height 图片高度
     * @return 水印图片
     */
    public static BufferedImage createWatermarkImage(WatermarkConfiguration config, int width, int height) {
        // 创建透明背景图片
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        
        // 填充完全透明
        Graphics2D g2d = image.createGraphics();
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.CLEAR, 0.0f));
        g2d.fillRect(0, 0, width, height);
        g2d.dispose();
        
        // 添加水印
        return addTextWatermark(image, config);
    }
    
    /**
     * 批量添加水印
     * @param images 图片列表
     * @param config 水印配置
     * @return 添加水印后的图片列表
     */
    public static List<BufferedImage> batchAddWatermark(List<BufferedImage> images, WatermarkConfiguration config) {
        List<BufferedImage> result = new ArrayList<>();
        for (BufferedImage image : images) {
            result.add(addTextWatermark(image, config));
        }
        return result;
    }
    
    /**
     * 保存图片到文件
     * @param image 图片
     * @param format 格式 (png, jpg等)
     * @param filePath 文件路径
     * @throws IOException IO异常
     */
    public static void saveImage(BufferedImage image, String format, String filePath) throws IOException {
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        ImageIO.write(image, format, file);
    }
    
    /**
     * 从文件加载图片
     * @param filePath 文件路径
     * @return BufferedImage对象
     * @throws IOException IO异常
     */
    public static BufferedImage loadImage(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("文件不存在: " + filePath);
        }
        return ImageIO.read(file);
    }
    
    /**
     * 预览水印效果（生成缩略图）
     * @param sourceImage 源图片
     * @param config 水印配置
     * @param previewWidth 预览宽度
     * @return 预览图片
     */
    public static BufferedImage previewWatermark(BufferedImage sourceImage, 
                                                  WatermarkConfiguration config, 
                                                  int previewWidth) {
        if (sourceImage == null) {
            return null;
        }
        
        // 计算缩放比例
        double scale = (double) previewWidth / sourceImage.getWidth();
        int previewHeight = (int) (sourceImage.getHeight() * scale);
        
        // 创建缩略图
        BufferedImage thumbnail = new BufferedImage(previewWidth, previewHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = thumbnail.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(sourceImage, 0, 0, previewWidth, previewHeight, null);
        g2d.dispose();
        
        // 调整配置参数以适应缩略图
        WatermarkConfiguration previewConfig;
        try {
            previewConfig = (WatermarkConfiguration) config.clone();
        } catch (CloneNotSupportedException e) {
            previewConfig = config;
        }
        previewConfig.setFontSize((int) (config.getFontSize() * scale));
        previewConfig.setHorizontalGap((int) (config.getHorizontalGap() * scale));
        previewConfig.setVerticalGap((int) (config.getVerticalGap() * scale));
        
        return addTextWatermark(thumbnail, previewConfig);
    }
}
