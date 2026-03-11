package cn.localhost01.seal;

import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * SealUtil工具类单元测试
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SealUtilTest {

    @TempDir
    static Path tempDir;

    private static SealConfiguration officialConfig;
    private static SealFont personFont;

    @BeforeAll
    static void setUp() {
        // 初始化公章配置
        officialConfig = new SealConfiguration();
        
        SealFont mainFont = new SealFont();
        mainFont.setFontText("测试专用章");
        mainFont.setFontFamily("楷体");
        mainFont.setFontSize(25);
        mainFont.setFontSpace(12.0);
        mainFont.setBold(true);
        mainFont.setMarginSize(10);
        officialConfig.setMainFont(mainFont);

        SealFont viceFont = new SealFont();
        viceFont.setFontText("测试单位");
        viceFont.setFontFamily("宋体");
        viceFont.setFontSize(22);
        viceFont.setFontSpace(12.0);
        viceFont.setBold(true);
        viceFont.setMarginSize(5);
        officialConfig.setViceFont(viceFont);

        SealFont centerFont = new SealFont();
        centerFont.setFontText("测");
        centerFont.setFontFamily("宋体");
        centerFont.setFontSize(40);
        centerFont.setBold(true);
        officialConfig.setCenterFont(centerFont);

        officialConfig.setImageSize(300);
        officialConfig.setBackgroudColor(Color.RED);
        officialConfig.setBorderCircle(new SealCircle(3, 140, 100));
        officialConfig.setBorderInnerCircle(new SealCircle(1, 135, 95));
        officialConfig.setInnerCircle(new SealCircle(2, 85, 45));

        // 初始化私章字体
        personFont = new SealFont();
        personFont.setFontText("张三");
        personFont.setFontFamily("楷体");
        personFont.setFontSize(120);
        personFont.setBold(true);
    }

    @Test
    @Order(1)
    @DisplayName("测试生成公章图片")
    void testBuildSeal() throws Exception {
        BufferedImage image = SealUtil.buildSeal(officialConfig);

        assertNotNull(image, "生成的图片不应为空");
        assertEquals(300, image.getWidth(), "图片宽度应为300");
        assertEquals(300, image.getHeight(), "图片高度应为300");
        assertEquals(BufferedImage.TYPE_4BYTE_ABGR, image.getType(), "图片类型应为ARGB");
    }

    @Test
    @Order(2)
    @DisplayName("测试生成公章并保存到文件")
    void testBuildAndStoreSeal() throws Exception {
        String filePath = tempDir.resolve("test_official_seal.png").toString();
        
        SealUtil.buildAndStoreSeal(officialConfig, filePath);

        File file = new File(filePath);
        assertTrue(file.exists(), "文件应该存在");
        assertTrue(file.length() > 0, "文件大小应大于0");
    }

    @Test
    @Order(3)
    @DisplayName("测试生成私章图片 - 2个字姓名")
    void testBuildPersonSealWith2Chars() throws Exception {
        SealFont font = new SealFont();
        font.setFontText("李四");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);

        assertNotNull(image, "生成的图片不应为空");
        assertEquals(300, image.getWidth(), "图片宽度应为300");
        assertEquals(300, image.getHeight(), "图片高度应为300");
    }

    @Test
    @Order(4)
    @DisplayName("测试生成私章图片 - 2个字姓名带追加字")
    void testBuildPersonSealWith2CharsAndAddString() throws Exception {
        SealFont font = new SealFont();
        font.setFontText("王五");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, "印");

        assertNotNull(image, "生成的图片不应为空");
        assertEquals(300, image.getWidth(), "图片宽度应为300");
        assertEquals(300, image.getHeight(), "图片高度应为300");
    }

    @Test
    @Order(5)
    @DisplayName("测试生成私章图片 - 3个字姓名")
    void testBuildPersonSealWith3Chars() throws Exception {
        SealFont font = new SealFont();
        font.setFontText("诸葛亮");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);

        assertNotNull(image, "生成的图片不应为空");
        assertEquals(300, image.getWidth(), "图片宽度应为300");
        assertEquals(300, image.getHeight(), "图片高度应为300");
    }

    @Test
    @Order(6)
    @DisplayName("测试生成私章图片 - 3个字姓名带追加字")
    void testBuildPersonSealWith3CharsAndAddString() throws Exception {
        SealFont font = new SealFont();
        font.setFontText("司马懿");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, "印");

        assertNotNull(image, "生成的图片不应为空");
        assertEquals(300, image.getWidth(), "图片宽度应为300");
        assertEquals(300, image.getHeight(), "图片高度应为300");
    }

    @Test
    @Order(7)
    @DisplayName("测试生成私章图片 - 4个字姓名")
    void testBuildPersonSealWith4Chars() throws Exception {
        SealFont font = new SealFont();
        font.setFontText("诸葛孔明");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);

        assertNotNull(image, "生成的图片不应为空");
        assertEquals(300, image.getWidth(), "图片宽度应为300");
        assertEquals(300, image.getHeight(), "图片高度应为300");
    }

    @Test
    @Order(8)
    @DisplayName("测试生成私章并保存到文件")
    void testBuildAndStorePersonSeal() throws Exception {
        String filePath = tempDir.resolve("test_person_seal.png").toString();
        
        SealUtil.buildAndStorePersonSeal(300, 16, personFont, "印", filePath);

        File file = new File(filePath);
        assertTrue(file.exists(), "文件应该存在");
        assertTrue(file.length() > 0, "文件大小应大于0");
    }

    @Test
    @Order(9)
    @DisplayName("测试生成图片字节数组")
    void testBuildBytes() throws Exception {
        BufferedImage image = SealUtil.buildSeal(officialConfig);
        byte[] bytes = SealUtil.buildBytes(image);

        assertNotNull(bytes, "字节数组不应为空");
        assertTrue(bytes.length > 0, "字节数组长度应大于0");
    }

    @Test
    @Order(10)
    @DisplayName("测试私章姓名为1个字时应抛出异常")
    void testBuildPersonSealWith1CharShouldThrowException() {
        SealFont font = new SealFont();
        font.setFontText("张");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        Exception exception = assertThrows(Exception.class, () -> {
            SealUtil.buildPersonSeal(300, 16, font, null);
        });

        assertTrue(exception.getMessage().contains("illegal"));
    }

    @Test
    @Order(11)
    @DisplayName("测试私章姓名超过4个字时应抛出异常")
    void testBuildPersonSealWith5CharsShouldThrowException() {
        SealFont font = new SealFont();
        font.setFontText("诸葛孔明亮");
        font.setFontFamily("楷体");
        font.setFontSize(120);
        font.setBold(true);

        Exception exception = assertThrows(Exception.class, () -> {
            SealUtil.buildPersonSeal(300, 16, font, null);
        });

        assertTrue(exception.getMessage().contains("illegal"));
    }

    @Test
    @Order(12)
    @DisplayName("测试公章配置缺少边框圆时应抛出异常")
    void testBuildSealWithoutBorderCircleShouldThrowException() {
        SealConfiguration config = new SealConfiguration();
        config.setMainFont(officialConfig.getMainFont());
        config.setImageSize(300);
        // 不设置borderCircle

        Exception exception = assertThrows(Exception.class, () -> {
            SealUtil.buildSeal(config);
        });

        assertTrue(exception.getMessage().contains("BorderCircle"));
    }

    @Test
    @Order(13)
    @DisplayName("测试不同尺寸的私章生成")
    void testBuildPersonSealWithDifferentSizes() throws Exception {
        int[] sizes = {100, 200, 300, 400, 500};
        
        for (int size : sizes) {
            BufferedImage image = SealUtil.buildPersonSeal(size, 16, personFont, "印");
            assertNotNull(image, size + "尺寸的图片不应为空");
            assertEquals(size, image.getWidth(), size + "尺寸的图片宽度应匹配");
            assertEquals(size, image.getHeight(), size + "尺寸的图片高度应匹配");
        }
    }

    @Test
    @Order(14)
    @DisplayName("测试不同颜色的公章生成")
    void testBuildSealWithDifferentColors() throws Exception {
        Color[] colors = {Color.RED, Color.BLUE, Color.BLACK};
        
        for (Color color : colors) {
            SealConfiguration config = new SealConfiguration();
            config.setMainFont(officialConfig.getMainFont());
            config.setImageSize(300);
            config.setBackgroudColor(color);
            config.setBorderCircle(new SealCircle(3, 140, 140));

            BufferedImage image = SealUtil.buildSeal(config);
            assertNotNull(image, color.toString() + "颜色的图片不应为空");
        }
    }
}
