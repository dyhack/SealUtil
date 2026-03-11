package cn.localhost01.seal.watermark;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @Description: 水印位置枚举单元测试
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkPositionTest {
    
    @Test
    public void testEnumValues() {
        WatermarkPosition[] positions = WatermarkPosition.values();
        assertEquals(8, positions.length);
    }
    
    @Test
    public void testTilePosition() {
        WatermarkPosition position = WatermarkPosition.TILE;
        assertEquals("平铺", position.getDisplayName());
        assertEquals("tile", position.getCode());
    }
    
    @Test
    public void testTopLeftPosition() {
        WatermarkPosition position = WatermarkPosition.TOP_LEFT;
        assertEquals("左上角", position.getDisplayName());
        assertEquals("top-left", position.getCode());
    }
    
    @Test
    public void testTopRightPosition() {
        WatermarkPosition position = WatermarkPosition.TOP_RIGHT;
        assertEquals("右上角", position.getDisplayName());
        assertEquals("top-right", position.getCode());
    }
    
    @Test
    public void testBottomLeftPosition() {
        WatermarkPosition position = WatermarkPosition.BOTTOM_LEFT;
        assertEquals("左下角", position.getDisplayName());
        assertEquals("bottom-left", position.getCode());
    }
    
    @Test
    public void testBottomRightPosition() {
        WatermarkPosition position = WatermarkPosition.BOTTOM_RIGHT;
        assertEquals("右下角", position.getDisplayName());
        assertEquals("bottom-right", position.getCode());
    }
    
    @Test
    public void testCenterPosition() {
        WatermarkPosition position = WatermarkPosition.CENTER;
        assertEquals("居中", position.getDisplayName());
        assertEquals("center", position.getCode());
    }
    
    @Test
    public void testTopCenterPosition() {
        WatermarkPosition position = WatermarkPosition.TOP_CENTER;
        assertEquals("顶部居中", position.getDisplayName());
        assertEquals("top-center", position.getCode());
    }
    
    @Test
    public void testBottomCenterPosition() {
        WatermarkPosition position = WatermarkPosition.BOTTOM_CENTER;
        assertEquals("底部居中", position.getDisplayName());
        assertEquals("bottom-center", position.getCode());
    }
    
    @Test
    public void testFromCodeValid() {
        assertEquals(WatermarkPosition.TILE, WatermarkPosition.fromCode("tile"));
        assertEquals(WatermarkPosition.TOP_LEFT, WatermarkPosition.fromCode("top-left"));
        assertEquals(WatermarkPosition.TOP_RIGHT, WatermarkPosition.fromCode("top-right"));
        assertEquals(WatermarkPosition.BOTTOM_LEFT, WatermarkPosition.fromCode("bottom-left"));
        assertEquals(WatermarkPosition.BOTTOM_RIGHT, WatermarkPosition.fromCode("bottom-right"));
        assertEquals(WatermarkPosition.CENTER, WatermarkPosition.fromCode("center"));
        assertEquals(WatermarkPosition.TOP_CENTER, WatermarkPosition.fromCode("top-center"));
        assertEquals(WatermarkPosition.BOTTOM_CENTER, WatermarkPosition.fromCode("bottom-center"));
    }
    
    @Test
    public void testFromCodeCaseInsensitive() {
        assertEquals(WatermarkPosition.TILE, WatermarkPosition.fromCode("TILE"));
        assertEquals(WatermarkPosition.CENTER, WatermarkPosition.fromCode("CENTER"));
        assertEquals(WatermarkPosition.TOP_LEFT, WatermarkPosition.fromCode("Top-Left"));
    }
    
    @Test
    public void testFromCodeInvalid() {
        assertEquals(WatermarkPosition.TILE, WatermarkPosition.fromCode("invalid"));
        assertEquals(WatermarkPosition.TILE, WatermarkPosition.fromCode(""));
        assertEquals(WatermarkPosition.TILE, WatermarkPosition.fromCode(null));
    }
    
    @Test
    public void testFromCodeDefault() {
        // 测试未知code时返回默认值TILE
        WatermarkPosition result = WatermarkPosition.fromCode("unknown-position");
        assertEquals(WatermarkPosition.TILE, result);
    }
}
