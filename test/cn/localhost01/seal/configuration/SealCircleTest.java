package cn.localhost01.seal.configuration;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SealCircle圆圈配置类单元测试
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SealCircleTest {

    @Test
    @Order(1)
    @DisplayName("测试构造函数")
    void testConstructor() {
        SealCircle circle = new SealCircle(3, 140, 100);

        assertEquals(3, circle.getLineSize(), "线宽应为3");
        assertEquals(140, circle.getWidth(), "宽度应为140");
        assertEquals(100, circle.getHeight(), "高度应为100");
    }

    @Test
    @Order(2)
    @DisplayName("测试不同参数的构造函数")
    void testConstructorWithVariousParameters() {
        SealCircle circle1 = new SealCircle(1, 50, 50);
        assertEquals(1, circle1.getLineSize());
        assertEquals(50, circle1.getWidth());
        assertEquals(50, circle1.getHeight());

        SealCircle circle2 = new SealCircle(5, 200, 200);
        assertEquals(5, circle2.getLineSize());
        assertEquals(200, circle2.getWidth());
        assertEquals(200, circle2.getHeight());

        SealCircle circle3 = new SealCircle(2, 140, 100);
        assertEquals(2, circle3.getLineSize());
        assertEquals(140, circle3.getWidth());
        assertEquals(100, circle3.getHeight());
    }

    @Test
    @Order(3)
    @DisplayName("测试圆形(宽高相等)")
    void testPerfectCircle() {
        SealCircle circle = new SealCircle(3, 100, 100);

        assertEquals(100, circle.getWidth(), "圆形宽度应为100");
        assertEquals(100, circle.getHeight(), "圆形高度应为100");
        assertEquals(circle.getWidth(), circle.getHeight(), "圆形宽高应相等");
    }

    @Test
    @Order(4)
    @DisplayName("测试椭圆形(宽高不等)")
    void testEllipse() {
        SealCircle circle = new SealCircle(3, 140, 100);

        assertEquals(140, circle.getWidth(), "椭圆宽度应为140");
        assertEquals(100, circle.getHeight(), "椭圆高度应为100");
        assertNotEquals(circle.getWidth(), circle.getHeight(), "椭圆宽高应不等");
    }

    @Test
    @Order(5)
    @DisplayName("测试边界值 - 线宽")
    void testLineSizeBoundaryValues() {
        SealCircle circle1 = new SealCircle(0, 100, 100);
        assertEquals(0, circle1.getLineSize(), "线宽为0应可设置");

        SealCircle circle2 = new SealCircle(1, 100, 100);
        assertEquals(1, circle2.getLineSize(), "最小线宽为1");

        SealCircle circle3 = new SealCircle(10, 100, 100);
        assertEquals(10, circle3.getLineSize(), "较大线宽应可设置");
    }

    @Test
    @Order(6)
    @DisplayName("测试边界值 - 宽度和高度")
    void testWidthHeightBoundaryValues() {
        SealCircle circle1 = new SealCircle(3, 1, 1);
        assertEquals(1, circle1.getWidth(), "最小宽度为1");
        assertEquals(1, circle1.getHeight(), "最小高度为1");

        SealCircle circle2 = new SealCircle(3, 500, 500);
        assertEquals(500, circle2.getWidth(), "大宽度应可设置");
        assertEquals(500, circle2.getHeight(), "大高度应可设置");

        SealCircle circle3 = new SealCircle(3, 0, 0);
        assertEquals(0, circle3.getWidth(), "宽度为0应可设置");
        assertEquals(0, circle3.getHeight(), "高度为0应可设置");
    }

    @Test
    @Order(7)
    @DisplayName("测试null值")
    void testNullValues() {
        SealCircle circle = new SealCircle(null, null, null);

        assertNull(circle.getLineSize(), "线宽可为null");
        assertNull(circle.getWidth(), "宽度可为null");
        assertNull(circle.getHeight(), "高度可为null");
    }

    @Test
    @Order(8)
    @DisplayName("测试多层圆圈配置")
    void testMultipleCircleConfiguration() {
        // 模拟公章的三层圆圈配置
        SealCircle borderCircle = new SealCircle(3, 140, 140);
        SealCircle borderInnerCircle = new SealCircle(1, 135, 135);
        SealCircle innerCircle = new SealCircle(2, 105, 105);

        assertTrue(borderCircle.getWidth() > borderInnerCircle.getWidth(), 
            "外边框应比内边框宽");
        assertTrue(borderInnerCircle.getWidth() > innerCircle.getWidth(), 
            "内边框应比内环线宽");

        assertTrue(borderCircle.getLineSize() > borderInnerCircle.getLineSize(), 
            "外边框线宽应比内边框粗");
    }

    @Test
    @Order(9)
    @DisplayName("测试椭圆章配置")
    void testEllipseSealConfiguration() {
        // 模拟椭圆章配置
        SealCircle borderCircle = new SealCircle(3, 140, 100);
        SealCircle borderInnerCircle = new SealCircle(1, 135, 95);
        SealCircle innerCircle = new SealCircle(2, 85, 45);

        assertEquals(140, borderCircle.getWidth());
        assertEquals(100, borderCircle.getHeight());
        assertEquals(3, borderCircle.getLineSize());

        assertEquals(135, borderInnerCircle.getWidth());
        assertEquals(95, borderInnerCircle.getHeight());

        assertEquals(85, innerCircle.getWidth());
        assertEquals(45, innerCircle.getHeight());
    }

    @Test
    @Order(10)
    @DisplayName("测试尺寸关系")
    void testDimensionRelationships() {
        int lineSize = 3;
        int width = 140;
        int height = 140;

        SealCircle circle = new SealCircle(lineSize, width, height);

        // 验证尺寸比例关系
        assertTrue(circle.getWidth() > circle.getLineSize(), "宽度应大于线宽");
        assertTrue(circle.getHeight() > circle.getLineSize(), "高度应大于线宽");
    }
}
