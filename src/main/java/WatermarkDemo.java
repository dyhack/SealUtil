import cn.localhost01.seal.watermark.*;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * @Description: 水印功能演示类
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkDemo {
    
    private static final String OUTPUT_DIR = "demo_output";
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       水印功能模块演示程序");
        System.out.println("========================================\n");
        
        // 创建输出目录
        File dir = new File(OUTPUT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        try {
            // 1. 演示各种位置的水印
            demoAllPositions();
            
            // 2. 演示不同透明度
            demoOpacity();
            
            // 3. 演示不同密度
            demoDensity();
            
            // 4. 演示图片水印
            demoImageWatermark();
            
            // 5. 演示配置持久化
            demoPersistence();
            
            // 6. 演示预览功能
            demoPreview();
            
            System.out.println("\n========================================");
            System.out.println("       演示完成！");
            System.out.println("   输出目录: " + OUTPUT_DIR);
            System.out.println("========================================");
            
        } catch (Exception e) {
            System.err.println("演示过程中发生错误: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 演示所有位置模式
     */
    private static void demoAllPositions() throws Exception {
        System.out.println("[演示1] 各种位置模式的水印...");
        
        BufferedImage baseImage = createSampleImage(600, 400, new Color(245, 245, 250));
        
        for (WatermarkPosition position : WatermarkPosition.values()) {
            WatermarkConfiguration config = WatermarkConfiguration.builder()
                    .text("位置: " + position.getDisplayName())
                    .opacity(0.4f)
                    .fontSize(24)
                    .fontFamily("楷体")
                    .color(new Color(100, 100, 100))
                    .rotation(30.0)
                    .position(position)
                    .build();
            
            if (position != WatermarkPosition.TILE) {
                config.setMarginX(40);
                config.setMarginY(40);
            } else {
                config.setHorizontalGap(150);
                config.setVerticalGap(120);
            }
            
            BufferedImage result = WatermarkUtil.addTextWatermark(baseImage, config);
            String fileName = OUTPUT_DIR + "/position_" + position.getCode() + ".png";
            WatermarkUtil.saveImage(result, "png", fileName);
            System.out.println("  已生成: " + fileName);
        }
        
        System.out.println("  ✓ 所有位置模式演示完成\n");
    }
    
    /**
     * 演示不同透明度
     */
    private static void demoOpacity() throws Exception {
        System.out.println("[演示2] 不同透明度的水印...");
        
        BufferedImage baseImage = createSampleImage(600, 200, Color.WHITE);
        float[] opacities = {0.1f, 0.3f, 0.5f, 0.7f, 0.9f};
        
        for (float opacity : opacities) {
            WatermarkConfiguration config = WatermarkConfiguration.builder()
                    .text("透明度: " + (int)(opacity * 100) + "%")
                    .opacity(opacity)
                    .fontSize(28)
                    .fontFamily("宋体")
                    .color(Color.DARK_GRAY)
                    .position(WatermarkPosition.CENTER)
                    .build();
            
            BufferedImage result = WatermarkUtil.addTextWatermark(baseImage, config);
            String fileName = OUTPUT_DIR + "/opacity_" + (int)(opacity * 100) + ".png";
            WatermarkUtil.saveImage(result, "png", fileName);
            System.out.println("  已生成: " + fileName);
        }
        
        System.out.println("  ✓ 透明度演示完成\n");
    }
    
    /**
     * 演示不同密度
     */
    private static void demoDensity() throws Exception {
        System.out.println("[演示3] 不同密度的水印...");
        
        BufferedImage baseImage = createSampleImage(600, 400, Color.WHITE);
        int[][] gaps = {{200, 180}, {150, 120}, {100, 80}, {80, 60}};
        
        for (int i = 0; i < gaps.length; i++) {
            WatermarkConfiguration config = WatermarkConfiguration.builder()
                    .text("密度" + (i + 1))
                    .opacity(0.3f)
                    .fontSize(20)
                    .color(Color.GRAY)
                    .position(WatermarkPosition.TILE)
                    .horizontalGap(gaps[i][0])
                    .verticalGap(gaps[i][1])
                    .build();
            
            BufferedImage result = WatermarkUtil.addTextWatermark(baseImage, config);
            String fileName = OUTPUT_DIR + "/density_" + (i + 1) + ".png";
            WatermarkUtil.saveImage(result, "png", fileName);
            System.out.println("  已生成: " + fileName + " (间距: " + gaps[i][0] + "x" + gaps[i][1] + ")");
        }
        
        System.out.println("  ✓ 密度演示完成\n");
    }
    
    /**
     * 演示图片水印
     */
    private static void demoImageWatermark() throws Exception {
        System.out.println("[演示4] 图片水印...");
        
        BufferedImage baseImage = createSampleImage(600, 400, new Color(240, 248, 255));
        
        // 创建水印图片
        BufferedImage watermarkImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = watermarkImage.createGraphics();
        g2d.setColor(new Color(70, 130, 180, 180));
        g2d.fillOval(0, 0, 100, 100);
        g2d.setColor(Color.WHITE);
        g2d.drawString("LOGO", 30, 55);
        g2d.dispose();
        
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setOpacity(0.5f);
        config.setPosition(WatermarkPosition.BOTTOM_RIGHT);
        config.setMarginX(30);
        config.setMarginY(30);
        config.setImageScale(0.6f);
        
        BufferedImage result = WatermarkUtil.addImageWatermark(baseImage, watermarkImage, config);
        String fileName = OUTPUT_DIR + "/image_watermark.png";
        WatermarkUtil.saveImage(result, "png", fileName);
        System.out.println("  已生成: " + fileName);
        
        // 平铺图片水印
        config.setPosition(WatermarkPosition.TILE);
        config.setHorizontalGap(150);
        config.setVerticalGap(120);
        BufferedImage tiledResult = WatermarkUtil.addImageWatermark(baseImage, watermarkImage, config);
        String tiledFileName = OUTPUT_DIR + "/image_watermark_tiled.png";
        WatermarkUtil.saveImage(tiledResult, "png", tiledFileName);
        System.out.println("  已生成: " + tiledFileName);
        
        System.out.println("  ✓ 图片水印演示完成\n");
    }
    
    /**
     * 演示配置持久化
     */
    private static void demoPersistence() throws Exception {
        System.out.println("[演示5] 配置持久化...");
        
        WatermarkStorage storage = new WatermarkStorage();
        
        // 创建配置
        WatermarkConfiguration config = WatermarkConfiguration.builder()
                .text("持久化测试水印")
                .opacity(0.45f)
                .fontSize(32)
                .fontFamily("楷体")
                .bold(true)
                .color(new Color(100, 100, 150))
                .rotation(25.0)
                .position(WatermarkPosition.TILE)
                .horizontalGap(160)
                .verticalGap(130)
                .build();
        
        // 保存到系统偏好设置
        storage.saveConfiguration(config);
        System.out.println("  配置已保存到系统偏好设置");
        
        // 导出到JSON
        String jsonPath = OUTPUT_DIR + "/watermark_config.json";
        storage.exportConfigurationAsJson(config, jsonPath);
        System.out.println("  配置已导出到: " + jsonPath);
        
        // 加载配置
        WatermarkConfiguration loaded = storage.loadConfiguration();
        System.out.println("  已加载配置: " + loaded.getText());
        System.out.println("  透明度: " + loaded.getOpacity());
        System.out.println("  字体大小: " + loaded.getFontSize());
        
        // 使用加载的配置生成水印
        BufferedImage baseImage = createSampleImage(600, 400, Color.WHITE);
        BufferedImage result = WatermarkUtil.addTextWatermark(baseImage, loaded);
        String fileName = OUTPUT_DIR + "/persistent_config.png";
        WatermarkUtil.saveImage(result, "png", fileName);
        System.out.println("  已生成: " + fileName);
        
        System.out.println("  ✓ 配置持久化演示完成\n");
    }
    
    /**
     * 演示预览功能
     */
    private static void demoPreview() throws Exception {
        System.out.println("[演示6] 预览功能...");
        
        // 创建大图
        BufferedImage largeImage = createSampleImage(1600, 1200, new Color(250, 250, 245));
        
        WatermarkConfiguration config = WatermarkConfiguration.builder()
                .text("预览测试水印")
                .opacity(0.35f)
                .fontSize(36)
                .fontFamily("宋体")
                .color(Color.DARK_GRAY)
                .rotation(30.0)
                .position(WatermarkPosition.TILE)
                .horizontalGap(200)
                .verticalGap(160)
                .build();
        
        // 生成预览（缩略图）
        BufferedImage preview = WatermarkUtil.previewWatermark(largeImage, config, 400);
        String previewFile = OUTPUT_DIR + "/preview_400px.png";
        WatermarkUtil.saveImage(preview, "png", previewFile);
        System.out.println("  已生成预览 (400px): " + previewFile);
        
        // 生成完整图
        BufferedImage full = WatermarkUtil.addTextWatermark(largeImage, config);
        String fullFile = OUTPUT_DIR + "/full_1600px.png";
        WatermarkUtil.saveImage(full, "png", fullFile);
        System.out.println("  已生成完整图 (1600px): " + fullFile);
        
        System.out.println("  ✓ 预览功能演示完成\n");
    }
    
    /**
     * 创建示例图片
     */
    private static BufferedImage createSampleImage(int width, int height, Color background) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        
        // 绘制背景
        g2d.setColor(background);
        g2d.fillRect(0, 0, width, height);
        
        // 绘制一些装饰性内容
        g2d.setColor(new Color(220, 220, 230));
        for (int i = 0; i < width; i += 40) {
            g2d.drawLine(i, 0, i, height);
        }
        for (int i = 0; i < height; i += 40) {
            g2d.drawLine(0, i, width, i);
        }
        
        // 绘制边框
        g2d.setColor(new Color(180, 180, 190));
        g2d.drawRect(0, 0, width - 1, height - 1);
        
        // 绘制标题区域
        g2d.setColor(new Color(200, 200, 210));
        g2d.fillRect(20, 20, width - 40, 40);
        
        g2d.dispose();
        return image;
    }
}
