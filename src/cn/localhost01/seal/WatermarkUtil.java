package cn.localhost01.seal;

import cn.localhost01.seal.configuration.WatermarkConfiguration;
import cn.localhost01.seal.configuration.WatermarkPosition;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Properties;

public abstract class WatermarkUtil {

    private static final String CONFIG_FILE_NAME = "watermark_config.properties";
    private static final String KEY_TEXT = "watermark.text";
    private static final String KEY_FONT_FAMILY = "watermark.font.family";
    private static final String KEY_FONT_SIZE = "watermark.font.size";
    private static final String KEY_BOLD = "watermark.font.bold";
    private static final String KEY_COLOR_RED = "watermark.color.red";
    private static final String KEY_COLOR_GREEN = "watermark.color.green";
    private static final String KEY_COLOR_BLUE = "watermark.color.blue";
    private static final String KEY_ALPHA = "watermark.alpha";
    private static final String KEY_POSITION = "watermark.position";
    private static final String KEY_HORIZONTAL_SPACING = "watermark.spacing.horizontal";
    private static final String KEY_VERTICAL_SPACING = "watermark.spacing.vertical";
    private static final String KEY_ROTATION = "watermark.rotation";
    private static final String KEY_MARGIN_X = "watermark.margin.x";
    private static final String KEY_MARGIN_Y = "watermark.margin.y";

    public static BufferedImage addWatermark(BufferedImage sourceImage, WatermarkConfiguration config) {
        if (sourceImage == null) {
            throw new IllegalArgumentException("Source image cannot be null");
        }
        if (config == null) {
            throw new IllegalArgumentException("Watermark configuration cannot be null");
        }

        int width = sourceImage.getWidth();
        int height = sourceImage.getHeight();

        BufferedImage resultImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = resultImage.createGraphics();

        g2d.drawImage(sourceImage, 0, 0, null);

        RenderingHints hints = new RenderingHints(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        hints.put(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        hints.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHints(hints);

        int fontStyle = config.isBold() ? Font.BOLD : Font.PLAIN;
        Font font = new Font(config.getFontFamily(), fontStyle, config.getFontSize());
        g2d.setFont(font);

        Color baseColor = config.getColor();
        Color watermarkColor = new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(),
                (int) (config.getAlpha() * 255));
        g2d.setColor(watermarkColor);

        FontMetrics fontMetrics = g2d.getFontMetrics();
        int textWidth = fontMetrics.stringWidth(config.getText());
        int textHeight = fontMetrics.getHeight();

        double rotationRadians = Math.toRadians(config.getRotationDegrees());

        switch (config.getPosition()) {
            case TILE:
                drawTiledWatermark(g2d, config, width, height, textWidth, textHeight, rotationRadians);
                break;
            case TOP_LEFT:
                drawPositionedWatermark(g2d, config, config.getMarginX(), config.getMarginY() + textHeight,
                        rotationRadians, textWidth, textHeight);
                break;
            case TOP_RIGHT:
                drawPositionedWatermark(g2d, config, width - textWidth - config.getMarginX(),
                        config.getMarginY() + textHeight, rotationRadians, textWidth, textHeight);
                break;
            case BOTTOM_LEFT:
                drawPositionedWatermark(g2d, config, config.getMarginX(), height - config.getMarginY(),
                        rotationRadians, textWidth, textHeight);
                break;
            case BOTTOM_RIGHT:
                drawPositionedWatermark(g2d, config, width - textWidth - config.getMarginX(),
                        height - config.getMarginY(), rotationRadians, textWidth, textHeight);
                break;
            case CENTER:
                drawPositionedWatermark(g2d, config, (width - textWidth) / 2, (height + textHeight) / 2,
                        rotationRadians, textWidth, textHeight);
                break;
        }

        g2d.dispose();
        return resultImage;
    }

    private static void drawTiledWatermark(Graphics2D g2d, WatermarkConfiguration config, int width, int height,
            int textWidth, int textHeight, double rotationRadians) {
        int hSpacing = config.getHorizontalSpacing();
        int vSpacing = config.getVerticalSpacing();

        AffineTransform originalTransform = g2d.getTransform();

        for (int y = -height; y < height * 2; y += vSpacing) {
            for (int x = -width; x < width * 2; x += hSpacing) {
                g2d.setTransform(originalTransform);
                g2d.rotate(rotationRadians, x + textWidth / 2.0, y + textHeight / 2.0);
                g2d.drawString(config.getText(), x, y);
            }
        }

        g2d.setTransform(originalTransform);
    }

    private static void drawPositionedWatermark(Graphics2D g2d, WatermarkConfiguration config, int x, int y,
            double rotationRadians, int textWidth, int textHeight) {
        AffineTransform originalTransform = g2d.getTransform();
        g2d.rotate(rotationRadians, x + textWidth / 2.0, y - textHeight / 2.0);
        g2d.drawString(config.getText(), x, y);
        g2d.setTransform(originalTransform);
    }

    public static BufferedImage addWatermarkToImageFile(String sourceImagePath, WatermarkConfiguration config)
            throws IOException {
        File sourceFile = new File(sourceImagePath);
        if (!sourceFile.exists()) {
            throw new FileNotFoundException("Source image file not found: " + sourceImagePath);
        }

        BufferedImage sourceImage = ImageIO.read(sourceFile);
        if (sourceImage == null) {
            throw new IOException("Unable to read image file: " + sourceImagePath);
        }

        return addWatermark(sourceImage, config);
    }

    public static void addWatermarkAndStore(String sourceImagePath, String targetImagePath,
            WatermarkConfiguration config) throws IOException {
        BufferedImage resultImage = addWatermarkToImageFile(sourceImagePath, config);
        storeImage(resultImage, targetImagePath);
    }

    public static void storeImage(BufferedImage image, String targetPath) throws IOException {
        File targetFile = new File(targetPath);
        File parentDir = targetFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        String formatName = getFormatName(targetPath);
        ImageIO.write(image, formatName, targetFile);
    }

    private static String getFormatName(String filePath) {
        int lastDotIndex = filePath.lastIndexOf('.');
        if (lastDotIndex > 0 && lastDotIndex < filePath.length() - 1) {
            return filePath.substring(lastDotIndex + 1).toLowerCase();
        }
        return "png";
    }

    public static byte[] imageToBytes(BufferedImage image, String format) throws IOException {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            ImageIO.write(image, format, baos);
            return baos.toByteArray();
        }
    }

    public static BufferedImage bytesToImage(byte[] bytes) throws IOException {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes)) {
            return ImageIO.read(bais);
        }
    }

    public static void saveConfiguration(WatermarkConfiguration config) throws IOException {
        saveConfiguration(config, getConfigFilePath());
    }

    public static void saveConfiguration(WatermarkConfiguration config, String filePath) throws IOException {
        Properties props = new Properties();

        props.setProperty(KEY_TEXT, config.getText());
        props.setProperty(KEY_FONT_FAMILY, config.getFontFamily());
        props.setProperty(KEY_FONT_SIZE, String.valueOf(config.getFontSize()));
        props.setProperty(KEY_BOLD, String.valueOf(config.isBold()));
        props.setProperty(KEY_COLOR_RED, String.valueOf(config.getColor().getRed()));
        props.setProperty(KEY_COLOR_GREEN, String.valueOf(config.getColor().getGreen()));
        props.setProperty(KEY_COLOR_BLUE, String.valueOf(config.getColor().getBlue()));
        props.setProperty(KEY_ALPHA, String.valueOf(config.getAlpha()));
        props.setProperty(KEY_POSITION, config.getPosition().name());
        props.setProperty(KEY_HORIZONTAL_SPACING, String.valueOf(config.getHorizontalSpacing()));
        props.setProperty(KEY_VERTICAL_SPACING, String.valueOf(config.getVerticalSpacing()));
        props.setProperty(KEY_ROTATION, String.valueOf(config.getRotationDegrees()));
        props.setProperty(KEY_MARGIN_X, String.valueOf(config.getMarginX()));
        props.setProperty(KEY_MARGIN_Y, String.valueOf(config.getMarginY()));

        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (FileOutputStream fos = new FileOutputStream(file)) {
            props.store(fos, "Watermark Configuration");
        }
    }

    public static WatermarkConfiguration loadConfiguration() throws IOException {
        return loadConfiguration(getConfigFilePath());
    }

    public static WatermarkConfiguration loadConfiguration(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new WatermarkConfiguration();
        }

        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(file)) {
            props.load(fis);
        }

        WatermarkConfiguration config = new WatermarkConfiguration();

        if (props.containsKey(KEY_TEXT)) {
            config.setText(props.getProperty(KEY_TEXT));
        }
        if (props.containsKey(KEY_FONT_FAMILY)) {
            config.setFontFamily(props.getProperty(KEY_FONT_FAMILY));
        }
        if (props.containsKey(KEY_FONT_SIZE)) {
            config.setFontSize(Integer.parseInt(props.getProperty(KEY_FONT_SIZE)));
        }
        if (props.containsKey(KEY_BOLD)) {
            config.setBold(Boolean.parseBoolean(props.getProperty(KEY_BOLD)));
        }
        if (props.containsKey(KEY_COLOR_RED) && props.containsKey(KEY_COLOR_GREEN)
                && props.containsKey(KEY_COLOR_BLUE)) {
            int r = Integer.parseInt(props.getProperty(KEY_COLOR_RED));
            int g = Integer.parseInt(props.getProperty(KEY_COLOR_GREEN));
            int b = Integer.parseInt(props.getProperty(KEY_COLOR_BLUE));
            config.setColor(new Color(r, g, b));
        }
        if (props.containsKey(KEY_ALPHA)) {
            config.setAlpha(Float.parseFloat(props.getProperty(KEY_ALPHA)));
        }
        if (props.containsKey(KEY_POSITION)) {
            config.setPosition(WatermarkPosition.valueOf(props.getProperty(KEY_POSITION)));
        }
        if (props.containsKey(KEY_HORIZONTAL_SPACING)) {
            config.setHorizontalSpacing(Integer.parseInt(props.getProperty(KEY_HORIZONTAL_SPACING)));
        }
        if (props.containsKey(KEY_VERTICAL_SPACING)) {
            config.setVerticalSpacing(Integer.parseInt(props.getProperty(KEY_VERTICAL_SPACING)));
        }
        if (props.containsKey(KEY_ROTATION)) {
            config.setRotationDegrees(Integer.parseInt(props.getProperty(KEY_ROTATION)));
        }
        if (props.containsKey(KEY_MARGIN_X)) {
            config.setMarginX(Integer.parseInt(props.getProperty(KEY_MARGIN_X)));
        }
        if (props.containsKey(KEY_MARGIN_Y)) {
            config.setMarginY(Integer.parseInt(props.getProperty(KEY_MARGIN_Y)));
        }

        return config;
    }

    private static String getConfigFilePath() {
        String userHome = System.getProperty("user.home");
        return userHome + File.separator + ".watermark" + File.separator + CONFIG_FILE_NAME;
    }

    public static BufferedImage createTextWatermarkImage(WatermarkConfiguration config, int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC, 0));
        g2d.fillRect(0, 0, width, height);
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC, 1));

        RenderingHints hints = new RenderingHints(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        hints.put(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHints(hints);

        int fontStyle = config.isBold() ? Font.BOLD : Font.PLAIN;
        Font font = new Font(config.getFontFamily(), fontStyle, config.getFontSize());
        g2d.setFont(font);

        Color baseColor = config.getColor();
        Color watermarkColor = new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(),
                (int) (config.getAlpha() * 255));
        g2d.setColor(watermarkColor);

        FontMetrics fontMetrics = g2d.getFontMetrics();
        int textWidth = fontMetrics.stringWidth(config.getText());
        int textHeight = fontMetrics.getHeight();

        double rotationRadians = Math.toRadians(config.getRotationDegrees());

        if (config.getPosition() == WatermarkPosition.TILE) {
            drawTiledWatermark(g2d, config, width, height, textWidth, textHeight, rotationRadians);
        } else {
            int x, y;
            switch (config.getPosition()) {
                case TOP_LEFT:
                    x = config.getMarginX();
                    y = config.getMarginY() + textHeight;
                    break;
                case TOP_RIGHT:
                    x = width - textWidth - config.getMarginX();
                    y = config.getMarginY() + textHeight;
                    break;
                case BOTTOM_LEFT:
                    x = config.getMarginX();
                    y = height - config.getMarginY();
                    break;
                case BOTTOM_RIGHT:
                    x = width - textWidth - config.getMarginX();
                    y = height - config.getMarginY();
                    break;
                case CENTER:
                default:
                    x = (width - textWidth) / 2;
                    y = (height + textHeight) / 2;
                    break;
            }
            drawPositionedWatermark(g2d, config, x, y, rotationRadians, textWidth, textHeight);
        }

        g2d.dispose();
        return image;
    }
}
