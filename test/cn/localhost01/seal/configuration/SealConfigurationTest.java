package cn.localhost01.seal.configuration;

import org.junit.jupiter.api.*;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SealConfiguration印章配置类单元测试
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SealConfigurationTest {

    @Test
    @Order(1)
    @DisplayName("测试默认构造函数")
    void testDefaultConstructor() {
        SealConfiguration config = new SealConfiguration();

        assertNull(config.getMainFont(), "默认主字体应为null");
        assertNull(config.getViceFont(), "默认副字体应为null");
        assertNull(config.getTitleFont(), "默认标题字体应为null");
        assertNull(config.getCenterFont(), "默认中心字体应为null");
        assertNull(config.getBorderCircle(), "默认边框圆应为null");
        assertNull(config.getBorderInnerCircle(), "默认内边框圆应为null");
        assertNull(config.getInnerCircle(), "默认内圆应为null");
        assertEquals(Color.RED, config.getBackgroudColor(), "默认背景色应为红色");
        assertEquals(300, config.getImageSize(), "默认图片尺寸应为300");
    }

    @Test
    @Order(2)
    @DisplayName("测试设置主字体")
    void testSetMainFont() {
        SealConfiguration config = new SealConfiguration();
        SealFont font = new SealFont("主文字");

        SealConfiguration returned = config.setMainFont(font);

        assertSame(font, config.getMainFont(), "主字体应设置成功");
        assertSame(config, returned, "应返回自身支持链式调用");
    }

    @Test
    @Order(3)
    @DisplayName("测试设置副字体")
    void testSetViceFont() {
        SealConfiguration config = new SealConfiguration();
        SealFont font = new SealFont("副文字");

        config.setViceFont(font);

        assertSame(font, config.getViceFont(), "副字体应设置成功");
    }

    @Test
    @Order(4)
    @DisplayName("测试设置标题字体")
    void testSetTitleFont() {
        SealConfiguration config = new SealConfiguration();
        SealFont font = new SealFont("标题文字");

        config.setTitleFont(font);

        assertSame(font, config.getTitleFont(), "标题字体应设置成功");
    }

    @Test
    @Order(5)
    @DisplayName("测试设置中心字体")
    void testSetCenterFont() {
        SealConfiguration config = new SealConfiguration();
        SealFont font = new SealFont("中心文字");

        config.setCenterFont(font);

        assertSame(font, config.getCenterFont(), "中心字体应设置成功");
    }

    @Test
    @Order(6)
    @DisplayName("测试设置边框圆")
    void testSetBorderCircle() {
        SealConfiguration config = new SealConfiguration();
        SealCircle circle = new SealCircle(3, 140, 140);

        config.setBorderCircle(circle);

        assertSame(circle, config.getBorderCircle(), "边框圆应设置成功");
    }

    @Test
    @Order(7)
    @DisplayName("测试设置内边框圆")
    void testSetBorderInnerCircle() {
        SealConfiguration config = new SealConfiguration();
        SealCircle circle = new SealCircle(1, 135, 135);

        config.setBorderInnerCircle(circle);

        assertSame(circle, config.getBorderInnerCircle(), "内边框圆应设置成功");
    }

    @Test
    @Order(8)
    @DisplayName("测试设置内圆")
    void testSetInnerCircle() {
        SealConfiguration config = new SealConfiguration();
        SealCircle circle = new SealCircle(2, 105, 105);

        config.setInnerCircle(circle);

        assertSame(circle, config.getInnerCircle(), "内圆应设置成功");
    }

    @Test
    @Order(9)
    @DisplayName("测试设置背景色")
    void testSetBackgroudColor() {
        SealConfiguration config = new SealConfiguration();

        config.setBackgroudColor(Color.BLUE);
        assertEquals(Color.BLUE, config.getBackgroudColor(), "背景色应变为蓝色");

        config.setBackgroudColor(Color.BLACK);
        assertEquals(Color.BLACK, config.getBackgroudColor(), "背景色应变为黑色");

        config.setBackgroudColor(Color.RED);
        assertEquals(Color.RED, config.getBackgroudColor(), "背景色应变为红色");
    }

    @Test
    @Order(10)
    @DisplayName("测试设置图片尺寸")
    void testSetImageSize() {
        SealConfiguration config = new SealConfiguration();

        config.setImageSize(500);
        assertEquals(500, config.getImageSize(), "图片尺寸应为500");

        config.setImageSize(100);
        assertEquals(100, config.getImageSize(), "图片尺寸应为100");
    }

    @Test
    @Order(11)
    @DisplayName("测试链式调用")
    void testFluentInterface() {
        SealFont mainFont = new SealFont("主文字").setFontFamily("楷体").setFontSize(25);
        SealFont viceFont = new SealFont("副文字").setFontFamily("宋体").setFontSize(22);
        SealFont centerFont = new SealFont("中心").setFontFamily("黑体").setFontSize(40);
        SealCircle borderCircle = new SealCircle(3, 140, 140);
        SealCircle borderInnerCircle = new SealCircle(1, 135, 135);
        SealCircle innerCircle = new SealCircle(2, 105, 105);

        SealConfiguration config = new SealConfiguration()
                .setMainFont(mainFont)
                .setViceFont(viceFont)
                .setCenterFont(centerFont)
                .setBorderCircle(borderCircle)
                .setBorderInnerCircle(borderInnerCircle)
                .setInnerCircle(innerCircle)
                .setBackgroudColor(Color.BLUE)
                .setImageSize(400);

        assertSame(mainFont, config.getMainFont());
        assertSame(viceFont, config.getViceFont());
        assertSame(centerFont, config.getCenterFont());
        assertSame(borderCircle, config.getBorderCircle());
        assertSame(borderInnerCircle, config.getBorderInnerCircle());
        assertSame(innerCircle, config.getInnerCircle());
        assertEquals(Color.BLUE, config.getBackgroudColor());
        assertEquals(400, config.getImageSize());
    }

    @Test
    @Order(12)
    @DisplayName("测试完整公章配置")
    void testCompleteOfficialSealConfiguration() {
        SealConfiguration config = new SealConfiguration();

        // 设置主字体
        SealFont mainFont = new SealFont();
        mainFont.setFontText("有限公司专用章");
        mainFont.setFontFamily("楷体");
        mainFont.setFontSize(25);
        mainFont.setFontSpace(12.0);
        mainFont.setBold(true);
        mainFont.setMarginSize(10);
        config.setMainFont(mainFont);

        // 设置副字体
        SealFont viceFont = new SealFont();
        viceFont.setFontText("123456789");
        viceFont.setFontFamily("宋体");
        viceFont.setFontSize(20);
        viceFont.setFontSpace(10.0);
        viceFont.setBold(true);
        viceFont.setMarginSize(5);
        config.setViceFont(viceFont);

        // 设置中心字体
        SealFont centerFont = new SealFont();
        centerFont.setFontText("★");
        centerFont.setFontFamily("宋体");
        centerFont.setFontSize(80);
        centerFont.setBold(true);
        config.setCenterFont(centerFont);

        // 设置圆圈
        config.setBorderCircle(new SealCircle(3, 140, 140));
        config.setBorderInnerCircle(new SealCircle(1, 135, 135));
        config.setInnerCircle(new SealCircle(2, 105, 105));

        // 设置其他
        config.setBackgroudColor(Color.RED);
        config.setImageSize(300);

        // 验证
        assertNotNull(config.getMainFont());
        assertEquals("有限公司专用章", config.getMainFont().getFontText());
        assertNotNull(config.getViceFont());
        assertNotNull(config.getCenterFont());
        assertNotNull(config.getBorderCircle());
        assertNotNull(config.getBorderInnerCircle());
        assertNotNull(config.getInnerCircle());
        assertEquals(Color.RED, config.getBackgroudColor());
        assertEquals(300, config.getImageSize());
    }

    @Test
    @Order(13)
    @DisplayName("测试椭圆章配置")
    void testEllipseSealConfiguration() {
        SealConfiguration config = new SealConfiguration();

        config.setBorderCircle(new SealCircle(3, 140, 100));
        config.setBorderInnerCircle(new SealCircle(1, 135, 95));
        config.setInnerCircle(new SealCircle(2, 85, 45));

        assertEquals(140, config.getBorderCircle().getWidth());
        assertEquals(100, config.getBorderCircle().getHeight());
        assertNotEquals(config.getBorderCircle().getWidth(), 
            config.getBorderCircle().getHeight(), "椭圆宽高应不等");
    }

    @Test
    @Order(14)
    @DisplayName("测试最小配置")
    void testMinimalConfiguration() {
        SealConfiguration config = new SealConfiguration();

        // 只设置必要的配置
        config.setMainFont(new SealFont("测试章"));
        config.setBorderCircle(new SealCircle(3, 140, 140));

        assertNotNull(config.getMainFont());
        assertNotNull(config.getBorderCircle());
        assertNull(config.getViceFont()); // 可选
        assertNull(config.getCenterFont()); // 可选
        assertEquals(Color.RED, config.getBackgroudColor()); // 默认值
        assertEquals(300, config.getImageSize()); // 默认值
    }

    @Test
    @Order(15)
    @DisplayName("测试边界值 - 图片尺寸")
    void testImageSizeBoundaryValues() {
        SealConfiguration config = new SealConfiguration();

        config.setImageSize(1);
        assertEquals(1, config.getImageSize(), "最小尺寸为1");

        config.setImageSize(1000);
        assertEquals(1000, config.getImageSize(), "大尺寸应可设置");

        config.setImageSize(null);
        assertNull(config.getImageSize(), "尺寸可为null");
    }
}
