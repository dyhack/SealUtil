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
 * @Description: 水印工具类单元测试
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkUtilTest {
    
    private BufferedImage testImage;
    private WatermarkConfiguration config;
    private static final String TEST_OUTPUT_DIR = "test_output";
    
    @Before
    public void setUp() {
        // 创建测试图片
        testImage = new BufferedImage(400, 300, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = testImage.createGraphics();
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, 400, 300);
        g2d.dispose();
        
        // 创建默认配置
        config = new WatermarkConfiguration();
        config.setText("测试水印");
        
        // 创建测试输出目录
        File dir = new File(TEST_OUTPUT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    @After
    public void tearDown() {
        testImage = null;
        config = null;
    }
    
    // ==================== 添加文字水印测试 ====================
    
    @Test
    public void testAddTextWatermarkWithNullImage() {
        BufferedImage result = WatermarkUtil.addTextWatermark(null, config);
        assertNull(result);
    }
    
    @Test
    public void testAddTextWatermarkWithNullConfig() {
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, null);
        assertEquals(testImage, result);
    }
    
    @Test
    public void testAddTextWatermarkBasic() {
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
        assertEquals(testImage.getWidth(), result.getWidth());
        assertEquals(testImage.getHeight(), result.getHeight());
    }
    
    @Test
    public void testAddTextWatermarkTile() {
        config.setPosition(WatermarkPosition.TILE);
        config.setHorizontalGap(100);
        config.setVerticalGap(80);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
        assertEquals(400, result.getWidth());
        assertEquals(300, result.getHeight());
    }
    
    @Test
    public void testAddTextWatermarkTopLeft() {
        config.setPosition(WatermarkPosition.TOP_LEFT);
        config.setMarginX(20);
        config.setMarginY(20);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkTopRight() {
        config.setPosition(WatermarkPosition.TOP_RIGHT);
        config.setMarginX(20);
        config.setMarginY(20);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkBottomLeft() {
        config.setPosition(WatermarkPosition.BOTTOM_LEFT);
        config.setMarginX(20);
        config.setMarginY(20);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkBottomRight() {
        config.setPosition(WatermarkPosition.BOTTOM_RIGHT);
        config.setMarginX(20);
        config.setMarginY(20);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkCenter() {
        config.setPosition(WatermarkPosition.CENTER);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkTopCenter() {
        config.setPosition(WatermarkPosition.TOP_CENTER);
        config.setMarginY(30);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkBottomCenter() {
        config.setPosition(WatermarkPosition.BOTTOM_CENTER);
        config.setMarginY(30);
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddTextWatermarkWithDifferentOpacity() {
        config.setOpacity(0.1f);
        BufferedImage result1 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result1);
        
        config.setOpacity(0.9f);
        BufferedImage result2 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result2);
    }
    
    @Test
    public void testAddTextWatermarkWithRotation() {
        config.setRotation(0);
        BufferedImage result1 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result1);
        
        config.setRotation(45);
        BufferedImage result2 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result2);
        
        config.setRotation(-30);
        BufferedImage result3 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result3);
    }
    
    @Test
    public void testAddTextWatermarkWithDifferentFonts() {
        config.setFontFamily("宋体");
        config.setFontSize(24);
        BufferedImage result1 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result1);
        
        config.setFontFamily("楷体");
        config.setFontSize(36);
        config.setBold(true);
        BufferedImage result2 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result2);
    }
    
    @Test
    public void testAddTextWatermarkWithDifferentColors() {
        config.setColor(Color.RED);
        BufferedImage result1 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result1);
        
        config.setColor(Color.BLUE);
        BufferedImage result2 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result2);
        
        config.setColor(new Color(128, 128, 128, 128));
        BufferedImage result3 = WatermarkUtil.addTextWatermark(testImage, config);
        assertNotNull(result3);
    }
    
    // ==================== 添加图片水印测试 ====================
    
    @Test
    public void testAddImageWatermarkWithNullSource() {
        BufferedImage watermark = new BufferedImage(50, 50, BufferedImage.TYPE_INT_ARGB);
        BufferedImage result = WatermarkUtil.addImageWatermark(null, watermark, config);
        assertNull(result);
    }
    
    @Test
    public void testAddImageWatermarkWithNullWatermark() {
        BufferedImage result = WatermarkUtil.addImageWatermark(testImage, null, config);
        assertEquals(testImage, result);
    }
    
    @Test
    public void testAddImageWatermarkBasic() {
        BufferedImage watermark = new BufferedImage(50, 50, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = watermark.createGraphics();
        g2d.setColor(Color.RED);
        g2d.fillRect(0, 0, 50, 50);
        g2d.dispose();
        
        config.setPosition(WatermarkPosition.CENTER);
        BufferedImage result = WatermarkUtil.addImageWatermark(testImage, watermark, config);
        assertNotNull(result);
        assertEquals(testImage.getWidth(), result.getWidth());
        assertEquals(testImage.getHeight(), result.getHeight());
    }
    
    @Test
    public void testAddImageWatermarkTile() {
        BufferedImage watermark = new BufferedImage(30, 30, BufferedImage.TYPE_INT_ARGB);
        config.setPosition(WatermarkPosition.TILE);
        config.setHorizontalGap(50);
        config.setVerticalGap(50);
        
        BufferedImage result = WatermarkUtil.addImageWatermark(testImage, watermark, config);
        assertNotNull(result);
    }
    
    @Test
    public void testAddImageWatermarkWithScale() {
        BufferedImage watermark = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        config.setImageScale(0.5f);
        config.setPosition(WatermarkPosition.CENTER);
        
        BufferedImage result = WatermarkUtil.addImageWatermark(testImage, watermark, config);
        assertNotNull(result);
    }
    
    // ==================== 创建水印图片测试 ====================
    
    @Test
    public void testCreateWatermarkImage() {
        BufferedImage result = WatermarkUtil.createWatermarkImage(config, 400, 300);
        assertNotNull(result);
        assertEquals(400, result.getWidth());
        assertEquals(300, result.getHeight());
    }
    
    @Test
    public void testCreateWatermarkImageTile() {
        config.setPosition(WatermarkPosition.TILE);
        BufferedImage result = WatermarkUtil.createWatermarkImage(config, 500, 400);
        assertNotNull(result);
        assertEquals(500, result.getWidth());
        assertEquals(400, result.getHeight());
    }
    
    // ==================== 批量添加水印测试 ====================
    
    @Test
    public void testBatchAddWatermark() {
        List<BufferedImage> images = new ArrayList<>();
        images.add(new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB));
        images.add(new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB));
        images.add(new BufferedImage(300, 300, BufferedImage.TYPE_INT_ARGB));
        
        List<BufferedImage> results = WatermarkUtil.batchAddWatermark(images, config);
        
        assertNotNull(results);
        assertEquals(3, results.size());
        for (BufferedImage result : results) {
            assertNotNull(result);
        }
    }
    
    @Test
    public void testBatchAddWatermarkEmptyList() {
        List<BufferedImage> images = new ArrayList<>();
        List<BufferedImage> results = WatermarkUtil.batchAddWatermark(images, config);
        
        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
    
    // ==================== 保存和加载图片测试 ====================
    
    @Test
    public void testSaveAndLoadImage() throws IOException {
        String filePath = TEST_OUTPUT_DIR + "/test_save.png";
        
        // 保存图片
        WatermarkUtil.saveImage(testImage, "png", filePath);
        
        // 验证文件存在
        File file = new File(filePath);
        assertTrue(file.exists());
        
        // 加载图片
        BufferedImage loaded = WatermarkUtil.loadImage(filePath);
        assertNotNull(loaded);
        assertEquals(testImage.getWidth(), loaded.getWidth());
        assertEquals(testImage.getHeight(), loaded.getHeight());
        
        // 清理
        file.delete();
    }
    
    @Test(expected = IOException.class)
    public void testLoadImageNotExists() throws IOException {
        WatermarkUtil.loadImage("/non/existent/path/image.png");
    }
    
    @Test
    public void testSaveImageCreatesDirectory() throws IOException {
        String filePath = TEST_OUTPUT_DIR + "/subdir/test.png";
        WatermarkUtil.saveImage(testImage, "png", filePath);
        
        File file = new File(filePath);
        assertTrue(file.exists());
        
        // 清理
        file.delete();
        new File(TEST_OUTPUT_DIR + "/subdir").delete();
    }
    
    // ==================== 预览水印测试 ====================
    
    @Test
    public void testPreviewWatermark() {
        BufferedImage largeImage = new BufferedImage(1000, 800, BufferedImage.TYPE_INT_ARGB);
        
        BufferedImage preview = WatermarkUtil.previewWatermark(largeImage, config, 200);
        assertNotNull(preview);
        assertEquals(200, preview.getWidth());
    }
    
    @Test
    public void testPreviewWatermarkNull() {
        BufferedImage preview = WatermarkUtil.previewWatermark(null, config, 200);
        assertNull(preview);
    }
    
    @Test
    public void testPreviewWatermarkWithSmallImage() {
        BufferedImage smallImage = new BufferedImage(100, 80, BufferedImage.TYPE_INT_ARGB);
        
        BufferedImage preview = WatermarkUtil.previewWatermark(smallImage, config, 200);
        assertNotNull(preview);
    }
    
    // ==================== 综合测试 ====================
    
    @Test
    public void testComplexWatermark() throws IOException {
        // 创建复杂配置
        WatermarkConfiguration complexConfig = WatermarkConfiguration.builder()
                .text("复杂水印测试")
                .fontFamily("楷体")
                .fontSize(28)
                .bold(true)
                .color(new Color(64, 64, 64))
                .opacity(0.4f)
                .rotation(-25)
                .position(WatermarkPosition.TILE)
                .horizontalGap(120)
                .verticalGap(100)
                .build();
        
        BufferedImage result = WatermarkUtil.addTextWatermark(testImage, complexConfig);
        assertNotNull(result);
        
        // 保存测试
        String filePath = TEST_OUTPUT_DIR + "/complex_watermark.png";
        WatermarkUtil.saveImage(result, "png", filePath);
        
        File file = new File(filePath);
        assertTrue(file.exists());
        
        // 清理
        file.delete();
    }
    
    @Test
    public void testAllPositions() throws IOException {
        for (WatermarkPosition position : WatermarkPosition.values()) {
            config.setPosition(position);
            BufferedImage result = WatermarkUtil.addTextWatermark(testImage, config);
            assertNotNull("Position " + position + " should not return null", result);
            
            String filePath = TEST_OUTPUT_DIR + "/watermark_" + position.getCode() + ".png";
            WatermarkUtil.saveImage(result, "png", filePath);
            
            new File(filePath).delete();
        }
    }
}
