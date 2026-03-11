package cn.localhost01.seal;

import cn.localhost01.seal.configuration.WatermarkConfiguration;
import cn.localhost01.seal.configuration.WatermarkPosition;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WatermarkUtilTest {

    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       WatermarkUtil Unit Tests        ");
        System.out.println("========================================\n");

        testDefaultConfiguration();
        testAlphaRange();
        testPositionValues();
        testAddWatermarkToImage();
        testTiledWatermark();
        testPositionedWatermarks();
        testConfigurationPersistence();
        testImageToBytesConversion();
        testCreateTextWatermarkImage();
        testNullSourceImage();
        testNullConfiguration();
        testCloneConfiguration();

        System.out.println("\n========================================");
        System.out.println("           Test Results                 ");
        System.out.println("========================================");
        System.out.println("Passed: " + testsPassed);
        System.out.println("Failed: " + testsFailed);
        System.out.println("Total:  " + (testsPassed + testsFailed));
        System.out.println("========================================");

        if (testsFailed > 0) {
            System.exit(1);
        }
    }

    private static void testDefaultConfiguration() {
        System.out.println("Test 1: Default Configuration Values");
        try {
            WatermarkConfiguration config = new WatermarkConfiguration();

            assert "WATERMARK".equals(config.getText()) : "Default text mismatch";
            assert "宋体".equals(config.getFontFamily()) : "Default font family mismatch";
            assert config.getFontSize() == 36 : "Default font size mismatch";
            assert config.isBold() : "Default bold mismatch";
            assert config.getColor().equals(Color.GRAY) : "Default color mismatch";
            assert Math.abs(config.getAlpha() - 0.3f) < 0.001 : "Default alpha mismatch";
            assert config.getPosition() == WatermarkPosition.TILE : "Default position mismatch";
            assert config.getHorizontalSpacing() == 150 : "Default horizontal spacing mismatch";
            assert config.getVerticalSpacing() == 100 : "Default vertical spacing mismatch";
            assert config.getRotationDegrees() == -30 : "Default rotation mismatch";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (AssertionError e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testAlphaRange() {
        System.out.println("Test 2: Alpha Range Validation");
        try {
            WatermarkConfiguration config = new WatermarkConfiguration();

            config.setAlpha(-0.5f);
            assert Math.abs(config.getAlpha() - 0.0f) < 0.001 : "Alpha below 0 should be clamped to 0";

            config.setAlpha(1.5f);
            assert Math.abs(config.getAlpha() - 1.0f) < 0.001 : "Alpha above 1 should be clamped to 1";

            config.setAlpha(0.5f);
            assert Math.abs(config.getAlpha() - 0.5f) < 0.001 : "Alpha within range should be preserved";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (AssertionError e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testPositionValues() {
        System.out.println("Test 3: Watermark Position Values");
        try {
            WatermarkPosition[] positions = WatermarkPosition.values();
            assert positions.length == 6 : "Should have 6 position values";

            assert WatermarkPosition.TILE != null : "TILE position should exist";
            assert WatermarkPosition.TOP_LEFT != null : "TOP_LEFT position should exist";
            assert WatermarkPosition.TOP_RIGHT != null : "TOP_RIGHT position should exist";
            assert WatermarkPosition.BOTTOM_LEFT != null : "BOTTOM_LEFT position should exist";
            assert WatermarkPosition.BOTTOM_RIGHT != null : "BOTTOM_RIGHT position should exist";
            assert WatermarkPosition.CENTER != null : "CENTER position should exist";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (AssertionError e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testAddWatermarkToImage() {
        System.out.println("Test 4: Add Watermark to Image");
        try {
            BufferedImage sourceImage = createTestImage(400, 300, Color.WHITE);

            WatermarkConfiguration config = new WatermarkConfiguration("TEST");
            config.setAlpha(0.5f);
            config.setPosition(WatermarkPosition.CENTER);

            BufferedImage resultImage = WatermarkUtil.addWatermark(sourceImage, config);

            assert resultImage != null : "Result image should not be null";
            assert resultImage.getWidth() == sourceImage.getWidth() : "Width should match";
            assert resultImage.getHeight() == sourceImage.getHeight() : "Height should match";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testTiledWatermark() {
        System.out.println("Test 5: Tiled Watermark");
        try {
            BufferedImage sourceImage = createTestImage(500, 400, Color.WHITE);

            WatermarkConfiguration config = new WatermarkConfiguration("SAMPLE");
            config.setPosition(WatermarkPosition.TILE);
            config.setHorizontalSpacing(100);
            config.setVerticalSpacing(80);
            config.setAlpha(0.3f);

            BufferedImage resultImage = WatermarkUtil.addWatermark(sourceImage, config);

            assert resultImage != null : "Result image should not be null";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testPositionedWatermarks() {
        System.out.println("Test 6: Positioned Watermarks");
        try {
            BufferedImage sourceImage = createTestImage(400, 300, Color.WHITE);

            WatermarkPosition[] positions = {
                    WatermarkPosition.TOP_LEFT,
                    WatermarkPosition.TOP_RIGHT,
                    WatermarkPosition.BOTTOM_LEFT,
                    WatermarkPosition.BOTTOM_RIGHT,
                    WatermarkPosition.CENTER
            };

            for (WatermarkPosition position : positions) {
                WatermarkConfiguration config = new WatermarkConfiguration("POS");
                config.setPosition(position);
                config.setAlpha(0.5f);

                BufferedImage resultImage = WatermarkUtil.addWatermark(sourceImage, config);
                assert resultImage != null : "Result for " + position + " should not be null";
            }

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testConfigurationPersistence() {
        System.out.println("Test 7: Configuration Persistence");
        try {
            Path tempDir = Files.createTempDirectory("watermark_test");
            String configPath = tempDir.toString() + File.separator + "test_config.properties";

            WatermarkConfiguration originalConfig = new WatermarkConfiguration("PERSIST_TEST");
            originalConfig.setFontFamily("Arial");
            originalConfig.setFontSize(48);
            originalConfig.setBold(false);
            originalConfig.setColor(Color.BLUE);
            originalConfig.setAlpha(0.7f);
            originalConfig.setPosition(WatermarkPosition.CENTER);
            originalConfig.setHorizontalSpacing(200);
            originalConfig.setVerticalSpacing(150);
            originalConfig.setRotationDegrees(-45);
            originalConfig.setMarginX(30);
            originalConfig.setMarginY(40);

            WatermarkUtil.saveConfiguration(originalConfig, configPath);

            File configFile = new File(configPath);
            assert configFile.exists() : "Config file should be created";

            WatermarkConfiguration loadedConfig = WatermarkUtil.loadConfiguration(configPath);

            assert "PERSIST_TEST".equals(loadedConfig.getText()) : "Text should match";
            assert "Arial".equals(loadedConfig.getFontFamily()) : "Font family should match";
            assert loadedConfig.getFontSize() == 48 : "Font size should match";
            assert !loadedConfig.isBold() : "Bold should match";
            assert loadedConfig.getColor().equals(Color.BLUE) : "Color should match";
            assert Math.abs(loadedConfig.getAlpha() - 0.7f) < 0.001 : "Alpha should match";
            assert loadedConfig.getPosition() == WatermarkPosition.CENTER : "Position should match";
            assert loadedConfig.getHorizontalSpacing() == 200 : "Horizontal spacing should match";
            assert loadedConfig.getVerticalSpacing() == 150 : "Vertical spacing should match";
            assert loadedConfig.getRotationDegrees() == -45 : "Rotation should match";
            assert loadedConfig.getMarginX() == 30 : "Margin X should match";
            assert loadedConfig.getMarginY() == 40 : "Margin Y should match";

            Files.deleteIfExists(new File(configPath).toPath());
            Files.deleteIfExists(tempDir);

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testImageToBytesConversion() {
        System.out.println("Test 8: Image to Bytes Conversion");
        try {
            BufferedImage sourceImage = createTestImage(200, 150, Color.RED);

            byte[] bytes = WatermarkUtil.imageToBytes(sourceImage, "png");

            assert bytes != null : "Bytes should not be null";
            assert bytes.length > 0 : "Bytes should have content";

            BufferedImage restoredImage = WatermarkUtil.bytesToImage(bytes);

            assert restoredImage != null : "Restored image should not be null";
            assert restoredImage.getWidth() == sourceImage.getWidth() : "Width should match";
            assert restoredImage.getHeight() == sourceImage.getHeight() : "Height should match";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testCreateTextWatermarkImage() {
        System.out.println("Test 9: Create Text Watermark Image");
        try {
            WatermarkConfiguration config = new WatermarkConfiguration("WATERMARK");
            config.setPosition(WatermarkPosition.TILE);
            config.setAlpha(0.5f);

            BufferedImage watermarkImage = WatermarkUtil.createTextWatermarkImage(config, 400, 300);

            assert watermarkImage != null : "Watermark image should not be null";
            assert watermarkImage.getWidth() == 400 : "Width should be 400";
            assert watermarkImage.getHeight() == 300 : "Height should be 300";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testNullSourceImage() {
        System.out.println("Test 10: Null Source Image Handling");
        try {
            WatermarkConfiguration config = new WatermarkConfiguration("TEST");
            boolean exceptionThrown = false;

            try {
                WatermarkUtil.addWatermark(null, config);
            } catch (IllegalArgumentException e) {
                exceptionThrown = true;
                assert e.getMessage().contains("Source image cannot be null") : "Should have correct error message";
            }

            assert exceptionThrown : "Should throw IllegalArgumentException for null source image";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testNullConfiguration() {
        System.out.println("Test 11: Null Configuration Handling");
        try {
            BufferedImage sourceImage = createTestImage(100, 100, Color.WHITE);
            boolean exceptionThrown = false;

            try {
                WatermarkUtil.addWatermark(sourceImage, null);
            } catch (IllegalArgumentException e) {
                exceptionThrown = true;
                assert e.getMessage().contains("Watermark configuration cannot be null") : "Should have correct error message";
            }

            assert exceptionThrown : "Should throw IllegalArgumentException for null configuration";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static void testCloneConfiguration() {
        System.out.println("Test 12: Clone Configuration");
        try {
            WatermarkConfiguration original = new WatermarkConfiguration("CLONE_TEST");
            original.setFontSize(50);
            original.setAlpha(0.8f);
            original.setColor(Color.RED);

            WatermarkConfiguration cloned = original.clone();

            assert cloned != original : "Cloned object should be different instance";
            assert "CLONE_TEST".equals(cloned.getText()) : "Text should match";
            assert cloned.getFontSize() == 50 : "Font size should match";
            assert Math.abs(cloned.getAlpha() - 0.8f) < 0.001 : "Alpha should match";
            assert cloned.getColor().equals(Color.RED) : "Color should match";

            cloned.setText("MODIFIED");
            assert "CLONE_TEST".equals(original.getText()) : "Original should not be affected by clone modification";

            testsPassed++;
            System.out.println("  ✓ PASSED\n");
        } catch (Exception e) {
            testsFailed++;
            System.out.println("  ✗ FAILED: " + e.getMessage() + "\n");
        }
    }

    private static BufferedImage createTestImage(int width, int height, Color color) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setColor(color);
        g2d.fillRect(0, 0, width, height);
        g2d.dispose();
        return image;
    }
}
