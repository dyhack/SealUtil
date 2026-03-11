package cn.localhost01.seal;

import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class SealUtilTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("===== SealUtil 单元测试开始 =====");
        System.out.println();

        testBuildCircleOfficialSeal();
        testBuildOvalOfficialSeal();
        testBuildPersonSealWithThreeChars();
        testBuildPersonSealWithFourChars();
        testBuildPersonSealWithYin();
        testBuildPersonSealWithInvalidText();
        testBuildBytes();
        testBuildAndStoreSeal();
        testBuildAndStorePersonSeal();
        testDifferentImageSizes();
        testSealConfiguration();
        testSealFontChainSetters();

        System.out.println();
        System.out.println("===== 测试结果 =====");
        System.out.println("通过: " + passed + " 个");
        System.out.println("失败: " + failed + " 个");
        System.out.println("总计: " + (passed + failed) + " 个");
    }

    private static void testBuildCircleOfficialSeal() throws Exception {
        try {
            SealConfiguration configuration = createDefaultConfig();
            configuration.setBorderCircle(new SealCircle(3, 140, 140));
            configuration.setBorderInnerCircle(new SealCircle(1, 135, 135));
            configuration.setInnerCircle(new SealCircle(2, 105, 105));

            BufferedImage image = SealUtil.buildSeal(configuration);

            assertNotNull("生成的印章图片不应为空", image);
            assertEquals("图片宽度应为300", 300, image.getWidth());
            assertEquals("图片高度应为300", 300, image.getHeight());
            assertEquals("图片类型应为TYPE_4BYTE_ABGR",
                BufferedImage.TYPE_4BYTE_ABGR, image.getType());

            pass("testBuildCircleOfficialSeal");
        } catch (Exception e) {
            fail("testBuildCircleOfficialSeal", e.getMessage());
        }
    }

    private static void testBuildOvalOfficialSeal() throws Exception {
        try {
            SealConfiguration configuration = createDefaultConfig();
            configuration.setBorderCircle(new SealCircle(3, 140, 100));
            configuration.setBorderInnerCircle(new SealCircle(1, 135, 95));
            configuration.setInnerCircle(new SealCircle(2, 85, 45));

            BufferedImage image = SealUtil.buildSeal(configuration);

            assertNotNull("生成的椭圆印章图片不应为空", image);
            assertEquals("图片宽度应为300", 300, image.getWidth());
            assertEquals("图片高度应为300", 300, image.getHeight());

            pass("testBuildOvalOfficialSeal");
        } catch (Exception e) {
            fail("testBuildOvalOfficialSeal", e.getMessage());
        }
    }

    private static void testBuildPersonSealWithThreeChars() throws Exception {
        try {
            SealFont font = new SealFont();
            font.setFontSize(120).setBold(true).setFontText("诸葛亮");

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);

            assertNotNull("生成的私章图片不应为空", image);
            assertEquals("私章图片宽度应为300", 300, image.getWidth());
            assertEquals("私章图片高度应为300", 300, image.getHeight());

            pass("testBuildPersonSealWithThreeChars");
        } catch (Exception e) {
            fail("testBuildPersonSealWithThreeChars", e.getMessage());
        }
    }

    private static void testBuildPersonSealWithFourChars() throws Exception {
        try {
            SealFont font = new SealFont();
            font.setFontSize(120).setBold(true).setFontText("诸葛孔明");

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);

            assertNotNull("生成的四字私章图片不应为空", image);
            assertEquals("私章图片宽度应为300", 300, image.getWidth());

            pass("testBuildPersonSealWithFourChars");
        } catch (Exception e) {
            fail("testBuildPersonSealWithFourChars", e.getMessage());
        }
    }

    private static void testBuildPersonSealWithYin() throws Exception {
        try {
            SealFont font = new SealFont();
            font.setFontSize(120).setBold(true).setFontText("诸葛");

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, "印");

            assertNotNull("生成的带印字私章图片不应为空", image);
            assertEquals("私章图片宽度应为300", 300, image.getWidth());

            pass("testBuildPersonSealWithYin");
        } catch (Exception e) {
            fail("testBuildPersonSealWithYin", e.getMessage());
        }
    }

    private static void testBuildPersonSealWithInvalidText() {
        try {
            SealFont font = new SealFont();
            font.setFontSize(120).setBold(true).setFontText("诸葛孔明测试");

            SealUtil.buildPersonSeal(300, 16, font, null);
            fail("testBuildPersonSealWithInvalidText", "应抛出异常");
        } catch (Exception e) {
            pass("testBuildPersonSealWithInvalidText");
        }
    }

    private static void testBuildBytes() throws Exception {
        try {
            SealConfiguration configuration = createDefaultConfig();
            configuration.setBorderCircle(new SealCircle(3, 140, 140));
            configuration.setBorderInnerCircle(new SealCircle(1, 135, 135));
            configuration.setInnerCircle(new SealCircle(2, 105, 105));

            BufferedImage image = SealUtil.buildSeal(configuration);
            byte[] bytes = SealUtil.buildBytes(image);

            assertNotNull("生成的byte数组不应为空", bytes);
            assertTrue("byte数组长度应大于0", bytes.length > 0);

            pass("testBuildBytes");
        } catch (Exception e) {
            fail("testBuildBytes", e.getMessage());
        }
    }

    private static void testBuildAndStoreSeal() throws Exception {
        try {
            SealConfiguration configuration = createDefaultConfig();
            configuration.setBorderCircle(new SealCircle(3, 140, 140));
            configuration.setBorderInnerCircle(new SealCircle(1, 135, 135));
            configuration.setInnerCircle(new SealCircle(2, 105, 105));

            String testPath = "img/test_seal.png";
            File file = new File(testPath);
            if (file.exists()) {
                file.delete();
            }

            SealUtil.buildAndStoreSeal(configuration, testPath);

            assertTrue("印章文件应已创建", file.exists());
            assertTrue("文件大小应大于0", file.length() > 0);

            file.delete();
            pass("testBuildAndStoreSeal");
        } catch (Exception e) {
            fail("testBuildAndStoreSeal", e.getMessage());
        }
    }

    private static void testBuildAndStorePersonSeal() throws Exception {
        try {
            SealFont font = new SealFont();
            font.setFontSize(120).setBold(true).setFontText("测试");

            String testPath = "img/test_person_seal.png";
            File file = new File(testPath);
            if (file.exists()) {
                file.delete();
            }

            SealUtil.buildAndStorePersonSeal(300, 16, font, "印", testPath);

            assertTrue("私章文件应已创建", file.exists());
            assertTrue("文件大小应大于0", file.length() > 0);

            file.delete();
            pass("testBuildAndStorePersonSeal");
        } catch (Exception e) {
            fail("testBuildAndStorePersonSeal", e.getMessage());
        }
    }

    private static void testDifferentImageSizes() throws Exception {
        try {
            int[] sizes = {200, 300, 400, 500};
            SealFont mainFont = createMainFont();
            SealFont viceFont = createViceFont();
            SealFont centerFont = createCenterFont();

            for (int size : sizes) {
                SealConfiguration config = new SealConfiguration();
                config.setMainFont(mainFont);
                config.setViceFont(viceFont);
                config.setCenterFont(centerFont);
                config.setImageSize(size);
                config.setBackgroudColor(Color.RED);

                int circleRadius = size * 140 / 300;
                config.setBorderCircle(new SealCircle(3, circleRadius, circleRadius));
                config.setBorderInnerCircle(new SealCircle(1, circleRadius - 5, circleRadius - 5));
                config.setInnerCircle(new SealCircle(2, circleRadius - 35, circleRadius - 35));

                BufferedImage image = SealUtil.buildSeal(config);

                assertNotNull("尺寸" + size + "的印章图片不应为空", image);
                assertEquals("图片宽度应为" + size, size, image.getWidth());
                assertEquals("图片高度应为" + size, size, image.getHeight());
            }

            pass("testDifferentImageSizes");
        } catch (Exception e) {
            fail("testDifferentImageSizes", e.getMessage());
        }
    }

    private static void testSealConfiguration() {
        try {
            SealConfiguration config = new SealConfiguration();

            config.setImageSize(400);
            assertEquals("图片尺寸应为400", 400, config.getImageSize());

            config.setBackgroudColor(Color.BLUE);
            assertEquals("背景颜色应为蓝色", Color.BLUE, config.getBackgroudColor());

            config.setMainFont(createMainFont());
            assertEquals("主文字应为'测试印章专用章'", "测试印章专用章",
                config.getMainFont().getFontText());

            SealCircle border = new SealCircle(3, 140, 140);
            config.setBorderCircle(border);
            assertEquals("边线宽度应为3", 3, config.getBorderCircle().getLineSize());
            assertEquals("边线半径应为140", 140, config.getBorderCircle().getWidth());

            pass("testSealConfiguration");
        } catch (Exception e) {
            fail("testSealConfiguration", e.getMessage());
        }
    }

    private static void testSealFontChainSetters() {
        try {
            SealFont font = new SealFont();
            font.setFontSize(30)
                .setBold(true)
                .setFontText("测试")
                .setFontFamily("楷体")
                .setMarginSize(10)
                .setFontSpace(15.0);

            assertEquals("字体大小应为30", Integer.valueOf(30), font.getFontSize());
            assertTrue("应为粗体", font.isBold());
            assertEquals("文字应为'测试'", "测试", font.getFontText());
            assertEquals("字体系列应为'楷体'", "楷体", font.getFontFamily());
            assertEquals("边距应为10", Integer.valueOf(10), font.getMarginSize());
            assertEquals("间距应为15.0", Double.valueOf(15.0), font.getFontSpace());

            pass("testSealFontChainSetters");
        } catch (Exception e) {
            fail("testSealFontChainSetters", e.getMessage());
        }
    }

    private static SealConfiguration createDefaultConfig() {
        SealConfiguration configuration = new SealConfiguration();
        configuration.setMainFont(createMainFont());
        configuration.setViceFont(createViceFont());
        configuration.setCenterFont(createCenterFont());
        configuration.setImageSize(300);
        configuration.setBackgroudColor(Color.RED);
        return configuration;
    }

    private static SealFont createMainFont() {
        SealFont mainFont = new SealFont();
        mainFont.setBold(true);
        mainFont.setFontFamily("宋体");
        mainFont.setMarginSize(10);
        mainFont.setFontText("测试印章专用章");
        mainFont.setFontSize(25);
        mainFont.setFontSpace(12.0);
        return mainFont;
    }

    private static SealFont createViceFont() {
        SealFont viceFont = new SealFont();
        viceFont.setBold(true);
        viceFont.setFontFamily("宋体");
        viceFont.setMarginSize(5);
        viceFont.setFontText("测试认证");
        viceFont.setFontSize(20);
        viceFont.setFontSpace(12.0);
        return viceFont;
    }

    private static SealFont createCenterFont() {
        SealFont centerFont = new SealFont();
        centerFont.setBold(true);
        centerFont.setFontFamily("宋体");
        centerFont.setFontText("★");
        centerFont.setFontSize(25);
        return centerFont;
    }

    private static void assertNotNull(String message, Object obj) {
        if (obj == null) {
            throw new RuntimeException(message);
        }
    }

    private static void assertEquals(String message, Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new RuntimeException(message + " 期望值: " + expected + " 实际值: " + actual);
        }
    }

    private static void assertTrue(String message, boolean condition) {
        if (!condition) {
            throw new RuntimeException(message);
        }
    }

    private static void pass(String testName) {
        System.out.println("[通过] " + testName);
        passed++;
    }

    private static void fail(String testName, String message) {
        System.out.println("[失败] " + testName + " - " + message);
        failed++;
    }
}
