package cn.localhost01.seal.watermark;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description: 水印功能集成测试
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkIntegrationTest {
    
    private WatermarkStorage storage;
    private static final String TEST_DIR = "test_integration";
    
    @Before
    public void setUp() {
        storage = new WatermarkStorage();
        storage.clearConfiguration();
        
        File dir = new File(TEST_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    @After
    public void tearDown() {
        storage.clearConfiguration();
        
        File dir = new File(TEST_DIR);
        if (dir.exists()) {
            for (File file : dir.listFiles()) {
                file.delete();
            }
            dir.delete();
        }
    }
    
    /**
     * 完整工作流程测试：配置 -> 保存 -> 加载 -> 应用水印
     */
    @Test
    public void testFullWorkflow() throws IOException {
        // 1. 创建配置
        WatermarkConfiguration config = WatermarkConfiguration.builder()
                .text("集成测试水印")
                .opacity(0.4f)
                .horizontalGap(150)
                .verticalGap(120)
                .fontFamily("楷体")
                .fontSize(28)
                .bold(true)
                .color(new Color(100, 100, 100))
                .rotation(30.0)
                .position(WatermarkPosition.TILE)
                .build();
        
        // 2. 保存配置
        storage.saveConfiguration(config);
        
        // 3. 加载配置
        WatermarkConfiguration loadedConfig = storage.loadConfiguration();
        assertNotNull(loadedConfig);
        
        // 4. 创建测试图片
        BufferedImage testImage = createTestImage(800, 600, Color.WHITE);
        
        // 5. 应用水印
        BufferedImage watermarkedImage = WatermarkUtil.addTextWatermark(testImage, loadedConfig);
        assertNotNull(watermarkedImage);
        
        // 6. 保存结果
        String outputPath = TEST_DIR + "/workflow_result.png";
        WatermarkUtil.saveImage(watermarkedImage, "png", outputPath);
        
        // 7. 验证文件
        File resultFile = new File(outputPath);
        assertTrue(resultFile.exists());
        assertTrue(resultFile.length() > 0);
    }
    
    /**
     * 测试所有位置模式的完整流程
     */
    @Test
    public void testAllPositionsWorkflow() throws IOException {
        BufferedImage testImage = createTestImage(600, 400, Color.WHITE);
        
        for (WatermarkPosition position : WatermarkPosition.values()) {
            // 清除之前的配置
            storage.clearConfiguration();
            
            // 创建配置
            WatermarkConfiguration config = new WatermarkConfiguration();
            config.setText("位置: " + position.getDisplayName());
            config.setPosition(position);
            config.setOpacity(0.5f);
            
            if (position != WatermarkPosition.TILE) {
                config.setMarginX(30);
                config.setMarginY(30);
            } else {
                config.setHorizontalGap(150);
                config.setVerticalGap(100);
            }
            
            // 保存配置
            storage.saveConfiguration(config);
            
            // 加载并应用
            WatermarkConfiguration loaded = storage.loadConfiguration();
            BufferedImage result = WatermarkUtil.addTextWatermark(testImage, loaded);
            
            assertNotNull("Position " + position + " failed", result);
            
            // 保存
            String filePath = TEST_DIR + "/position_" + position.getCode() + ".png";
            WatermarkUtil.saveImage(result, "png", filePath);
            
            assertTrue(new File(filePath).exists());
        }
    }
    
    /**
     * 测试配置导出导入的完整流程
     */
    @Test
    public void testExportImportWorkflow() throws IOException, ClassNotFoundException {
        // 1. 创建原始配置
        WatermarkConfiguration original = WatermarkConfiguration.builder()
                .text("导出导入测试")
                .opacity(0.6f)
                .horizontalGap(140)
                .verticalGap(110)
                .fontFamily("宋体")
                .fontSize(32)
                .bold(false)
                .color(Color.DARK_GRAY)
                .rotation(-20.0)
                .position(WatermarkPosition.TOP_RIGHT)
                .marginX(40)
                .marginY(50)
                .build();
        
        // 2. 导出为二进制
        String binaryPath = TEST_DIR + "/config.bin";
        storage.exportConfiguration(original, binaryPath);
        
        // 3. 导出为JSON
        String jsonPath = TEST_DIR + "/config.json";
        storage.exportConfigurationAsJson(original, jsonPath);
        
        // 4. 从二进制导入
        WatermarkConfiguration importedBinary = storage.importConfiguration(binaryPath);
        
        // 5. 从JSON导入
        WatermarkConfiguration importedJson = storage.importConfigurationFromJson(jsonPath);
        
        // 6. 验证两者一致
        assertEquals(importedBinary.getText(), importedJson.getText());
        assertEquals(importedBinary.getOpacity(), importedJson.getOpacity(), 0.001);
        assertEquals(importedBinary.getFontSize(), importedJson.getFontSize());
        assertEquals(importedBinary.getPosition(), importedJson.getPosition());
        
        // 7. 应用到图片验证
        BufferedImage testImage = createTestImage(500, 400, Color.WHITE);
        
        BufferedImage resultBinary = WatermarkUtil.addTextWatermark(testImage, importedBinary);
        BufferedImage resultJson = WatermarkUtil.addTextWatermark(testImage, importedJson);
        
        assertNotNull(resultBinary);
        assertNotNull(resultJson);
    }
    
    /**
     * 测试批量处理流程
     */
    @Test
    public void testBatchProcessingWorkflow() throws IOException {
        // 创建配置
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setText("批量水印");
        config.setPosition(WatermarkPosition.TILE);
        config.setOpacity(0.3f);
        config.setHorizontalGap(200);
        config.setVerticalGap(150);
        
        // 创建多张测试图片
        List<BufferedImage> images = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            images.add(createTestImage(400 + i * 50, 300 + i * 50, 
                    new Color(240 - i * 20, 240 - i * 20, 250)));
        }
        
        // 批量添加水印
        List<BufferedImage> results = WatermarkUtil.batchAddWatermark(images, config);
        
        assertEquals(images.size(), results.size());
        
        // 保存所有结果
        for (int i = 0; i < results.size(); i++) {
            String filePath = TEST_DIR + "/batch_" + i + ".png";
            WatermarkUtil.saveImage(results.get(i), "png", filePath);
            assertTrue(new File(filePath).exists());
        }
    }
    
    /**
     * 测试预览功能
     */
    @Test
    public void testPreviewWorkflow() throws IOException {
        // 创建大图片
        BufferedImage largeImage = createTestImage(2000, 1500, Color.WHITE);
        
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setText("预览测试");
        config.setFontSize(48);
        config.setOpacity(0.4f);
        config.setPosition(WatermarkPosition.TILE);
        
        // 生成预览
        BufferedImage preview = WatermarkUtil.previewWatermark(largeImage, config, 300);
        
        assertNotNull(preview);
        assertEquals(300, preview.getWidth());
        
        // 保存预览
        String previewPath = TEST_DIR + "/preview.png";
        WatermarkUtil.saveImage(preview, "png", previewPath);
        assertTrue(new File(previewPath).exists());
    }
    
    /**
     * 测试图片水印流程
     */
    @Test
    public void testImageWatermarkWorkflow() throws IOException {
        // 创建源图片
        BufferedImage sourceImage = createTestImage(600, 400, Color.WHITE);
        
        // 创建水印图片
        BufferedImage watermarkImage = new BufferedImage(80, 80, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = watermarkImage.createGraphics();
        g2d.setColor(new Color(255, 0, 0, 180));
        g2d.fillOval(0, 0, 80, 80);
        g2d.dispose();
        
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setOpacity(0.5f);
        config.setPosition(WatermarkPosition.CENTER);
        config.setImageScale(1.0f);
        
        // 应用图片水印
        BufferedImage result = WatermarkUtil.addImageWatermark(sourceImage, watermarkImage, config);
        assertNotNull(result);
        
        // 保存
        String outputPath = TEST_DIR + "/image_watermark.png";
        WatermarkUtil.saveImage(result, "png", outputPath);
        assertTrue(new File(outputPath).exists());
    }
    
    /**
     * 测试透明水印图片创建
     */
    @Test
    public void testTransparentWatermarkImageWorkflow() throws IOException {
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setText("透明水印");
        config.setOpacity(0.5f);
        config.setFontSize(36);
        config.setColor(Color.BLUE);
        config.setPosition(WatermarkPosition.TILE);
        config.setHorizontalGap(150);
        config.setVerticalGap(120);
        config.setRotation(30.0);
        
        // 创建纯水印图片
        BufferedImage watermarkOnly = WatermarkUtil.createWatermarkImage(config, 800, 600);
        assertNotNull(watermarkOnly);
        
        // 保存
        String outputPath = TEST_DIR + "/watermark_only.png";
        WatermarkUtil.saveImage(watermarkOnly, "png", outputPath);
        assertTrue(new File(outputPath).exists());
        
        // 验证尺寸
        assertEquals(800, watermarkOnly.getWidth());
        assertEquals(600, watermarkOnly.getHeight());
    }
    
    /**
     * 测试配置修改和重新应用
     */
    @Test
    public void testConfigurationModificationWorkflow() throws IOException {
        BufferedImage testImage = createTestImage(500, 400, Color.WHITE);
        
        // 初始配置
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setText("初始水印");
        config.setOpacity(0.3f);
        config.setColor(Color.GRAY);
        
        // 第一次应用
        BufferedImage result1 = WatermarkUtil.addTextWatermark(testImage, config);
        WatermarkUtil.saveImage(result1, "png", TEST_DIR + "/version1.png");
        
        // 修改配置
        config.setText("修改后水印");
        config.setOpacity(0.7f);
        config.setColor(Color.RED);
        config.setFontSize(36);
        
        // 第二次应用
        BufferedImage result2 = WatermarkUtil.addTextWatermark(testImage, config);
        WatermarkUtil.saveImage(result2, "png", TEST_DIR + "/version2.png");
        
        // 验证两个文件都存在且不同
        File file1 = new File(TEST_DIR + "/version1.png");
        File file2 = new File(TEST_DIR + "/version2.png");
        
        assertTrue(file1.exists());
        assertTrue(file2.exists());
        assertTrue(file1.length() != file2.length());
    }
    
    /**
     * 测试持久化配置在重启后的恢复
     */
    @Test
    public void testConfigurationPersistenceAcrossSessions() {
        // 创建并保存配置
        WatermarkConfiguration config = WatermarkConfiguration.builder()
                .text("持久化测试")
                .opacity(0.55f)
                .fontSize(40)
                .color(Color.MAGENTA)
                .position(WatermarkPosition.BOTTOM_RIGHT)
                .build();
        
        storage.saveConfiguration(config);
        
        // 模拟新会话：创建新的存储实例
        WatermarkStorage newStorage = new WatermarkStorage();
        WatermarkConfiguration loaded = newStorage.loadConfiguration();
        
        assertEquals(config.getText(), loaded.getText());
        assertEquals(config.getOpacity(), loaded.getOpacity(), 0.001);
        assertEquals(config.getFontSize(), loaded.getFontSize());
        assertEquals(config.getColor(), loaded.getColor());
        assertEquals(config.getPosition(), loaded.getPosition());
    }
    
    // ==================== 辅助方法 ====================
    
    private BufferedImage createTestImage(int width, int height, Color backgroundColor) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setColor(backgroundColor);
        g2d.fillRect(0, 0, width, height);
        g2d.dispose();
        return image;
    }
}
