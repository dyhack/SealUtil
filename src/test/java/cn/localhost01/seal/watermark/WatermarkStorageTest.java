package cn.localhost01.seal.watermark;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

import java.awt.Color;
import java.io.File;
import java.io.IOException;

/**
 * @Description: 水印存储类单元测试
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkStorageTest {
    
    private WatermarkStorage storage;
    private WatermarkConfiguration config;
    private static final String TEST_DIR = "test_storage";
    
    @Before
    public void setUp() {
        storage = new WatermarkStorage();
        
        config = new WatermarkConfiguration();
        config.setText("存储测试");
        config.setOpacity(0.5f);
        config.setFontSize(30);
        config.setColor(Color.BLUE);
        config.setPosition(WatermarkPosition.CENTER);
        
        File dir = new File(TEST_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    @After
    public void tearDown() {
        // 清理测试配置
        storage.clearConfiguration();
        
        // 清理测试目录
        File dir = new File(TEST_DIR);
        if (dir.exists()) {
            for (File file : dir.listFiles()) {
                file.delete();
            }
            dir.delete();
        }
    }
    
    // ==================== 保存和加载测试 ====================
    
    @Test
    public void testSaveAndLoadConfiguration() {
        // 保存配置
        storage.saveConfiguration(config);
        
        // 加载配置
        WatermarkConfiguration loaded = storage.loadConfiguration();
        
        assertNotNull(loaded);
        assertEquals(config.getText(), loaded.getText());
        assertEquals(config.getOpacity(), loaded.getOpacity(), 0.001);
        assertEquals(config.getFontSize(), loaded.getFontSize());
        assertEquals(config.getColor(), loaded.getColor());
        assertEquals(config.getPosition(), loaded.getPosition());
    }
    
    @Test
    public void testSaveNullConfiguration() {
        // 保存null不应该抛出异常
        storage.saveConfiguration(null);
        
        // 加载应该返回默认配置
        WatermarkConfiguration loaded = storage.loadConfiguration();
        assertNotNull(loaded);
    }
    
    @Test
    public void testLoadDefaultConfiguration() {
        // 清除配置
        storage.clearConfiguration();
        
        // 加载应该返回默认配置
        WatermarkConfiguration loaded = storage.loadConfiguration();
        
        assertNotNull(loaded);
        assertEquals(WatermarkConfiguration.DEFAULT_OPACITY, loaded.getOpacity(), 0.001);
        assertEquals(WatermarkConfiguration.DEFAULT_FONT_SIZE, loaded.getFontSize());
        assertEquals(WatermarkConfiguration.DEFAULT_FONT_FAMILY, loaded.getFontFamily());
        assertEquals(WatermarkPosition.TILE, loaded.getPosition());
    }
    
    @Test
    public void testClearConfiguration() {
        // 保存自定义配置
        config.setText("自定义文本");
        config.setOpacity(0.8f);
        storage.saveConfiguration(config);
        
        // 清除配置
        storage.clearConfiguration();
        
        // 加载应该返回默认配置
        WatermarkConfiguration loaded = storage.loadConfiguration();
        assertEquals(WatermarkConfiguration.DEFAULT_OPACITY, loaded.getOpacity(), 0.001);
    }
    
    // ==================== 导出和导入测试 ====================
    
    @Test
    public void testExportAndImportConfiguration() throws IOException, ClassNotFoundException {
        String filePath = TEST_DIR + "/config.dat";
        
        // 导出配置
        storage.exportConfiguration(config, filePath);
        
        // 验证文件存在
        File file = new File(filePath);
        assertTrue(file.exists());
        
        // 导入配置
        WatermarkConfiguration imported = storage.importConfiguration(filePath);
        
        assertNotNull(imported);
        assertEquals(config.getText(), imported.getText());
        assertEquals(config.getOpacity(), imported.getOpacity(), 0.001);
        assertEquals(config.getFontSize(), imported.getFontSize());
        assertEquals(config.getColor().getRGB(), imported.getColor().getRGB());
        assertEquals(config.getPosition(), imported.getPosition());
    }
    
    @Test(expected = IOException.class)
    public void testImportNonExistentFile() throws IOException, ClassNotFoundException {
        storage.importConfiguration("/non/existent/file.dat");
    }
    
    // ==================== JSON导出和导入测试 ====================
    
    @Test
    public void testExportAndImportConfigurationAsJson() throws IOException {
        String filePath = TEST_DIR + "/config.json";
        
        // 设置完整配置
        config.setText("JSON测试");
        config.setOpacity(0.6f);
        config.setHorizontalGap(150);
        config.setVerticalGap(120);
        config.setFontFamily("楷体");
        config.setFontSize(36);
        config.setBold(true);
        config.setColor(new Color(100, 150, 200));
        config.setRotation(45.0);
        config.setPosition(WatermarkPosition.TOP_RIGHT);
        config.setMarginX(30);
        config.setMarginY(40);
        config.setUseImage(true);
        config.setImagePath("/path/to/image.png");
        config.setImageScale(0.8f);
        
        // 导出为JSON
        storage.exportConfigurationAsJson(config, filePath);
        
        // 验证文件存在
        File file = new File(filePath);
        assertTrue(file.exists());
        
        // 导入JSON
        WatermarkConfiguration imported = storage.importConfigurationFromJson(filePath);
        
        assertNotNull(imported);
        assertEquals(config.getText(), imported.getText());
        assertEquals(config.getOpacity(), imported.getOpacity(), 0.001);
        assertEquals(config.getHorizontalGap(), imported.getHorizontalGap());
        assertEquals(config.getVerticalGap(), imported.getVerticalGap());
        assertEquals(config.getFontFamily(), imported.getFontFamily());
        assertEquals(config.getFontSize(), imported.getFontSize());
        assertEquals(config.isBold(), imported.isBold());
        assertEquals(config.getColor().getRGB(), imported.getColor().getRGB());
        assertEquals(config.getRotation(), imported.getRotation(), 0.001);
        assertEquals(config.getPosition(), imported.getPosition());
        assertEquals(config.getMarginX(), imported.getMarginX());
        assertEquals(config.getMarginY(), imported.getMarginY());
        assertEquals(config.isUseImage(), imported.isUseImage());
        assertEquals(config.getImagePath(), imported.getImagePath());
        assertEquals(config.getImageScale(), imported.getImageScale(), 0.001);
    }
    
    @Test
    public void testExportConfigurationAsJsonCreatesDirectory() throws IOException {
        String filePath = TEST_DIR + "/subdir/config.json";
        
        storage.exportConfigurationAsJson(config, filePath);
        
        File file = new File(filePath);
        assertTrue(file.exists());
    }
    
    @Test
    public void testImportJsonWithDefaults() throws IOException {
        String filePath = TEST_DIR + "/minimal.json";
        
        // 创建最小JSON
        String minimalJson = "{\"opacity\": 0.5, \"text\": \"最小配置\"}";
        try (java.io.FileWriter writer = new java.io.FileWriter(filePath)) {
            writer.write(minimalJson);
        }
        
        WatermarkConfiguration imported = storage.importConfigurationFromJson(filePath);
        
        assertNotNull(imported);
        assertEquals(0.5f, imported.getOpacity(), 0.001);
        assertEquals("最小配置", imported.getText());
        // 其他值应该使用默认值
        assertEquals(WatermarkConfiguration.DEFAULT_FONT_SIZE, imported.getFontSize());
    }
    
    // ==================== 综合测试 ====================
    
    @Test
    public void testConfigurationPersistence() {
        // 创建复杂配置
        WatermarkConfiguration original = WatermarkConfiguration.builder()
                .text("持久化测试")
                .opacity(0.75f)
                .horizontalGap(130)
                .verticalGap(110)
                .fontFamily("宋体")
                .fontSize(32)
                .bold(true)
                .color(Color.RED)
                .rotation(30.0)
                .position(WatermarkPosition.BOTTOM_CENTER)
                .marginX(25)
                .marginY(35)
                .useImage(false)
                .imagePath("")
                .imageScale(1.2f)
                .build();
        
        // 保存
        storage.saveConfiguration(original);
        
        // 加载
        WatermarkConfiguration loaded = storage.loadConfiguration();
        
        // 验证所有属性
        assertEquals(original.getText(), loaded.getText());
        assertEquals(original.getOpacity(), loaded.getOpacity(), 0.001);
        assertEquals(original.getHorizontalGap(), loaded.getHorizontalGap());
        assertEquals(original.getVerticalGap(), loaded.getVerticalGap());
        assertEquals(original.getFontFamily(), loaded.getFontFamily());
        assertEquals(original.getFontSize(), loaded.getFontSize());
        assertEquals(original.isBold(), loaded.isBold());
        assertEquals(original.getColor(), loaded.getColor());
        assertEquals(original.getRotation(), loaded.getRotation(), 0.001);
        assertEquals(original.getPosition(), loaded.getPosition());
        assertEquals(original.getMarginX(), loaded.getMarginX());
        assertEquals(original.getMarginY(), loaded.getMarginY());
        assertEquals(original.isUseImage(), loaded.isUseImage());
        assertEquals(original.getImagePath(), loaded.getImagePath());
        assertEquals(original.getImageScale(), loaded.getImageScale(), 0.001);
    }
    
    @Test
    public void testMultipleSaveAndLoad() {
        // 第一次保存
        config.setText("第一次");
        config.setOpacity(0.3f);
        storage.saveConfiguration(config);
        
        WatermarkConfiguration first = storage.loadConfiguration();
        assertEquals("第一次", first.getText());
        assertEquals(0.3f, first.getOpacity(), 0.001);
        
        // 第二次保存
        config.setText("第二次");
        config.setOpacity(0.7f);
        storage.saveConfiguration(config);
        
        WatermarkConfiguration second = storage.loadConfiguration();
        assertEquals("第二次", second.getText());
        assertEquals(0.7f, second.getOpacity(), 0.001);
    }
}
