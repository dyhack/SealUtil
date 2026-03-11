package cn.localhost01.seal.watermark;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

import java.awt.Color;

/**
 * @Description: 水印配置类单元测试
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkConfigurationTest {
    
    private WatermarkConfiguration config;
    
    @Before
    public void setUp() {
        config = new WatermarkConfiguration();
    }
    
    @After
    public void tearDown() {
        config = null;
    }
    
    // ==================== 透明度测试 ====================
    
    @Test
    public void testOpacityDefault() {
        assertEquals(WatermarkConfiguration.DEFAULT_OPACITY, config.getOpacity(), 0.001);
    }
    
    @Test
    public void testOpacityValidRange() {
        config.setOpacity(0.5f);
        assertEquals(0.5f, config.getOpacity(), 0.001);
        
        config.setOpacity(0.0f);
        assertEquals(0.0f, config.getOpacity(), 0.001);
        
        config.setOpacity(1.0f);
        assertEquals(1.0f, config.getOpacity(), 0.001);
    }
    
    @Test
    public void testOpacityBoundary() {
        config.setOpacity(-0.5f);
        assertEquals(0.0f, config.getOpacity(), 0.001);
        
        config.setOpacity(1.5f);
        assertEquals(1.0f, config.getOpacity(), 0.001);
    }
    
    // ==================== 密度测试 ====================
    
    @Test
    public void testGapDefault() {
        assertEquals(WatermarkConfiguration.DEFAULT_HORIZONTAL_GAP, config.getHorizontalGap());
        assertEquals(WatermarkConfiguration.DEFAULT_VERTICAL_GAP, config.getVerticalGap());
    }
    
    @Test
    public void testHorizontalGapValid() {
        config.setHorizontalGap(150);
        assertEquals(150, config.getHorizontalGap());
    }
    
    @Test
    public void testVerticalGapValid() {
        config.setVerticalGap(200);
        assertEquals(200, config.getVerticalGap());
    }
    
    @Test
    public void testGapMinimum() {
        config.setHorizontalGap(5);
        assertEquals(10, config.getHorizontalGap());
        
        config.setVerticalGap(0);
        assertEquals(10, config.getVerticalGap());
    }
    
    // ==================== 水印内容测试 ====================
    
    @Test
    public void testTextDefault() {
        assertEquals("水印文本", config.getText());
    }
    
    @Test
    public void testTextValid() {
        config.setText("测试水印");
        assertEquals("测试水印", config.getText());
    }
    
    @Test
    public void testTextNull() {
        config.setText(null);
        assertEquals("", config.getText());
    }
    
    @Test
    public void testFontFamilyDefault() {
        assertEquals(WatermarkConfiguration.DEFAULT_FONT_FAMILY, config.getFontFamily());
    }
    
    @Test
    public void testFontFamilyValid() {
        config.setFontFamily("楷体");
        assertEquals("楷体", config.getFontFamily());
    }
    
    @Test
    public void testFontFamilyNull() {
        config.setFontFamily(null);
        assertEquals(WatermarkConfiguration.DEFAULT_FONT_FAMILY, config.getFontFamily());
    }
    
    @Test
    public void testFontSizeDefault() {
        assertEquals(WatermarkConfiguration.DEFAULT_FONT_SIZE, config.getFontSize());
    }
    
    @Test
    public void testFontSizeValid() {
        config.setFontSize(36);
        assertEquals(36, config.getFontSize());
    }
    
    @Test
    public void testFontSizeMinimum() {
        config.setFontSize(5);
        assertEquals(8, config.getFontSize());
    }
    
    @Test
    public void testBoldDefault() {
        assertFalse(config.isBold());
    }
    
    @Test
    public void testBoldValid() {
        config.setBold(true);
        assertTrue(config.isBold());
    }
    
    @Test
    public void testColorDefault() {
        assertEquals(WatermarkConfiguration.DEFAULT_COLOR, config.getColor());
    }
    
    @Test
    public void testColorValid() {
        Color red = Color.RED;
        config.setColor(red);
        assertEquals(red, config.getColor());
    }
    
    @Test
    public void testColorNull() {
        config.setColor(null);
        assertEquals(WatermarkConfiguration.DEFAULT_COLOR, config.getColor());
    }
    
    @Test
    public void testRotationDefault() {
        assertEquals(WatermarkConfiguration.DEFAULT_ROTATION, config.getRotation(), 0.001);
    }
    
    @Test
    public void testRotationValid() {
        config.setRotation(45.0);
        assertEquals(45.0, config.getRotation(), 0.001);
    }
    
    // ==================== 位置控制测试 ====================
    
    @Test
    public void testPositionDefault() {
        assertEquals(WatermarkPosition.TILE, config.getPosition());
    }
    
    @Test
    public void testPositionValid() {
        config.setPosition(WatermarkPosition.CENTER);
        assertEquals(WatermarkPosition.CENTER, config.getPosition());
    }
    
    @Test
    public void testPositionNull() {
        config.setPosition(null);
        assertEquals(WatermarkPosition.TILE, config.getPosition());
    }
    
    @Test
    public void testMarginDefault() {
        assertEquals(20, config.getMarginX());
        assertEquals(20, config.getMarginY());
    }
    
    @Test
    public void testMarginValid() {
        config.setMarginX(50);
        config.setMarginY(60);
        assertEquals(50, config.getMarginX());
        assertEquals(60, config.getMarginY());
    }
    
    @Test
    public void testMarginMinimum() {
        config.setMarginX(-10);
        config.setMarginY(-5);
        assertEquals(0, config.getMarginX());
        assertEquals(0, config.getMarginY());
    }
    
    // ==================== 图片水印测试 ====================
    
    @Test
    public void testUseImageDefault() {
        assertFalse(config.isUseImage());
    }
    
    @Test
    public void testUseImageValid() {
        config.setUseImage(true);
        assertTrue(config.isUseImage());
    }
    
    @Test
    public void testImagePathValid() {
        config.setImagePath("/path/to/watermark.png");
        assertEquals("/path/to/watermark.png", config.getImagePath());
    }
    
    @Test
    public void testImageScaleDefault() {
        assertEquals(1.0f, config.getImageScale(), 0.001);
    }
    
    @Test
    public void testImageScaleValid() {
        config.setImageScale(0.5f);
        assertEquals(0.5f, config.getImageScale(), 0.001);
    }
    
    @Test
    public void testImageScaleBoundary() {
        config.setImageScale(0.05f);
        assertEquals(0.1f, config.getImageScale(), 0.001);
        
        config.setImageScale(10.0f);
        assertEquals(5.0f, config.getImageScale(), 0.001);
    }
    
    // ==================== Builder模式测试 ====================
    
    @Test
    public void testBuilder() {
        WatermarkConfiguration builtConfig = WatermarkConfiguration.builder()
                .opacity(0.6f)
                .text("Builder测试")
                .fontSize(32)
                .bold(true)
                .color(Color.BLUE)
                .position(WatermarkPosition.TOP_LEFT)
                .build();
        
        assertEquals(0.6f, builtConfig.getOpacity(), 0.001);
        assertEquals("Builder测试", builtConfig.getText());
        assertEquals(32, builtConfig.getFontSize());
        assertTrue(builtConfig.isBold());
        assertEquals(Color.BLUE, builtConfig.getColor());
        assertEquals(WatermarkPosition.TOP_LEFT, builtConfig.getPosition());
    }
    
    // ==================== 克隆测试 ====================
    
    @Test
    public void testClone() throws CloneNotSupportedException {
        config.setOpacity(0.7f);
        config.setText("克隆测试");
        config.setColor(Color.GREEN);
        
        WatermarkConfiguration cloned = (WatermarkConfiguration) config.clone();
        
        assertEquals(config.getOpacity(), cloned.getOpacity(), 0.001);
        assertEquals(config.getText(), cloned.getText());
        assertEquals(config.getColor(), cloned.getColor());
        
        // 验证是深拷贝
        cloned.setOpacity(0.3f);
        assertEquals(0.7f, config.getOpacity(), 0.001);
    }
    
    // ==================== 构造方法测试 ====================
    
    @Test
    public void testDefaultConstructor() {
        WatermarkConfiguration newConfig = new WatermarkConfiguration();
        assertNotNull(newConfig);
        assertEquals("水印文本", newConfig.getText());
    }
    
    @Test
    public void testTextConstructor() {
        WatermarkConfiguration newConfig = new WatermarkConfiguration("自定义文本");
        assertEquals("自定义文本", newConfig.getText());
    }
}
