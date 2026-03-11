package cn.localhost01.seal.configuration;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SealFont字体配置类单元测试
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SealFontTest {

    @Test
    @Order(1)
    @DisplayName("测试默认构造函数")
    void testDefaultConstructor() {
        SealFont font = new SealFont();

        assertNull(font.getFontText(), "默认字体文本应为null");
        assertTrue(font.isBold(), "默认应为加粗");
        assertEquals("宋体", font.getFontFamily(), "默认字体应为宋体");
        assertNull(font.getFontSize(), "默认字号应为null");
        assertNull(font.getFontSpace(), "默认字距应为null");
        assertNull(font.getMarginSize(), "默认边距应为null");
    }

    @Test
    @Order(2)
    @DisplayName("测试带参数的构造函数")
    void testParameterizedConstructor() {
        SealFont font = new SealFont("测试文字");

        assertEquals("测试文字", font.getFontText(), "字体文本应匹配");
        assertTrue(font.isBold(), "应为加粗");
        assertEquals("宋体", font.getFontFamily(), "字体应为宋体");
    }

    @Test
    @Order(3)
    @DisplayName("测试设置字体文本")
    void testSetFontText() {
        SealFont font = new SealFont();
        SealFont returned = font.setFontText("新文字");

        assertEquals("新文字", font.getFontText(), "字体文本应更新");
        assertSame(font, returned, "应返回自身支持链式调用");
    }

    @Test
    @Order(4)
    @DisplayName("测试设置字体家族")
    void testSetFontFamily() {
        SealFont font = new SealFont();
        font.setFontFamily("楷体");

        assertEquals("楷体", font.getFontFamily(), "字体家族应更新");
    }

    @Test
    @Order(5)
    @DisplayName("测试设置字号")
    void testSetFontSize() {
        SealFont font = new SealFont();
        font.setFontSize(25);

        assertEquals(25, font.getFontSize(), "字号应更新");
    }

    @Test
    @Order(6)
    @DisplayName("测试设置字距")
    void testSetFontSpace() {
        SealFont font = new SealFont();
        font.setFontSpace(12.5);

        assertEquals(12.5, font.getFontSpace(), "字距应更新");
    }

    @Test
    @Order(7)
    @DisplayName("测试设置边距")
    void testSetMarginSize() {
        SealFont font = new SealFont();
        font.setMarginSize(10);

        assertEquals(10, font.getMarginSize(), "边距应更新");
    }

    @Test
    @Order(8)
    @DisplayName("测试设置加粗")
    void testSetBold() {
        SealFont font = new SealFont();
        
        font.setBold(false);
        assertFalse(font.isBold(), "应取消加粗");

        font.setBold(true);
        assertTrue(font.isBold(), "应设置为加粗");
    }

    @Test
    @Order(9)
    @DisplayName("测试链式调用")
    void testFluentInterface() {
        SealFont font = new SealFont()
                .setFontText("链式调用测试")
                .setFontFamily("黑体")
                .setFontSize(30)
                .setFontSpace(15.0)
                .setMarginSize(20)
                .setBold(false);

        assertEquals("链式调用测试", font.getFontText());
        assertEquals("黑体", font.getFontFamily());
        assertEquals(30, font.getFontSize());
        assertEquals(15.0, font.getFontSpace());
        assertEquals(20, font.getMarginSize());
        assertFalse(font.isBold());
    }

    @Test
    @Order(10)
    @DisplayName("测试获取系统支持的字体列表")
    void testGetSupportFontNames() {
        String[] fontNames = SealFont.getSupportFontNames();

        assertNotNull(fontNames, "字体列表不应为空");
        assertTrue(fontNames.length > 0, "应至少有一种字体");
        
        // 检查常见字体是否存在
        boolean hasSongTi = false;
        boolean hasKaiTi = false;
        for (String name : fontNames) {
            if (name.contains("宋体") || name.contains("SimSun")) {
                hasSongTi = true;
            }
            if (name.contains("楷体") || name.contains("KaiTi")) {
                hasKaiTi = true;
            }
        }
        assertTrue(hasSongTi, "应包含宋体");
    }

    @Test
    @Order(11)
    @DisplayName("测试各种字体设置")
    void testVariousFontFamilies() {
        String[] families = {"宋体", "楷体", "黑体", "微软雅黑", "仿宋", "隶书"};
        
        for (String family : families) {
            SealFont font = new SealFont();
            font.setFontFamily(family);
            assertEquals(family, font.getFontFamily(), family + "应设置成功");
        }
    }

    @Test
    @Order(12)
    @DisplayName("测试边界值 - 字号")
    void testFontSizeBoundaryValues() {
        SealFont font = new SealFont();
        
        font.setFontSize(1);
        assertEquals(1, font.getFontSize(), "最小字号应可设置");
        
        font.setFontSize(500);
        assertEquals(500, font.getFontSize(), "大字号应可设置");
        
        font.setFontSize(0);
        assertEquals(0, font.getFontSize(), "0字号应可设置");
        
        font.setFontSize(-1);
        assertEquals(-1, font.getFontSize(), "负字号应可设置(业务逻辑层验证)");
    }

    @Test
    @Order(13)
    @DisplayName("测试边界值 - 字距")
    void testFontSpaceBoundaryValues() {
        SealFont font = new SealFont();
        
        font.setFontSpace(0.0);
        assertEquals(0.0, font.getFontSpace(), "0字距应可设置");
        
        font.setFontSpace(-10.0);
        assertEquals(-10.0, font.getFontSpace(), "负字距应可设置");
        
        font.setFontSpace(100.0);
        assertEquals(100.0, font.getFontSpace(), "大字距应可设置");
    }
}
