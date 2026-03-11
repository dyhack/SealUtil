import cn.localhost01.seal.SealUtil;
import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 简单测试运行器
 * 使用Java内置断言进行测试
 */
public class SimpleTestRunner {

    private static int testCount = 0;
    private static int passCount = 0;
    private static int failCount = 0;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      印章生成器单元测试开始");
        System.out.println("========================================\n");

        // 配置类测试
        runSealFontTests();
        runSealCircleTests();
        runSealConfigurationTests();

        // 核心工具类测试
        runSealUtilTests();

        // 打印测试报告
        System.out.println("\n========================================");
        System.out.println("           测试报告");
        System.out.println("========================================");
        System.out.println("总测试数: " + testCount);
        System.out.println("通过: " + passCount);
        System.out.println("失败: " + failCount);
        System.out.println("通过率: " + (testCount > 0 ? (passCount * 100 / testCount) : 0) + "%");
        System.out.println("========================================");

        if (failCount > 0) {
            System.exit(1);
        }
    }

    private static void runSealFontTests() {
        System.out.println("\n【SealFont 字体配置测试】");
        System.out.println("------------------------------");

        test("默认构造函数", () -> {
            SealFont font = new SealFont();
            assert font.getFontText() == null : "默认字体文本应为null";
            assert font.isBold() : "默认应为加粗";
            assert "宋体".equals(font.getFontFamily()) : "默认字体应为宋体";
        });

        test("带参数构造函数", () -> {
            SealFont font = new SealFont("测试文字");
            assert "测试文字".equals(font.getFontText()) : "字体文本应匹配";
        });

        test("设置字体文本", () -> {
            SealFont font = new SealFont();
            font.setFontText("新文字");
            assert "新文字".equals(font.getFontText()) : "字体文本应更新";
        });

        test("设置字体家族", () -> {
            SealFont font = new SealFont();
            font.setFontFamily("楷体");
            assert "楷体".equals(font.getFontFamily()) : "字体家族应更新";
        });

        test("设置字号", () -> {
            SealFont font = new SealFont();
            font.setFontSize(25);
            assert font.getFontSize() == 25 : "字号应更新";
        });

        test("设置字距", () -> {
            SealFont font = new SealFont();
            font.setFontSpace(12.5);
            assert font.getFontSpace() == 12.5 : "字距应更新";
        });

        test("设置加粗", () -> {
            SealFont font = new SealFont();
            font.setBold(false);
            assert !font.isBold() : "应取消加粗";
            font.setBold(true);
            assert font.isBold() : "应设置为加粗";
        });

        test("链式调用", () -> {
            SealFont font = new SealFont()
                    .setFontText("链式调用测试")
                    .setFontFamily("黑体")
                    .setFontSize(30)
                    .setFontSpace(15.0)
                    .setBold(false);
            assert "链式调用测试".equals(font.getFontText()) : "文本应匹配";
            assert "黑体".equals(font.getFontFamily()) : "字体应匹配";
            assert font.getFontSize() == 30 : "字号应匹配";
            assert font.getFontSpace() == 15.0 : "字距应匹配";
            assert !font.isBold() : "不应加粗";
        });

        test("获取系统字体列表", () -> {
            String[] fontNames = SealFont.getSupportFontNames();
            assert fontNames != null : "字体列表不应为空";
            assert fontNames.length > 0 : "应至少有一种字体";
        });
    }

    private static void runSealCircleTests() {
        System.out.println("\n【SealCircle 圆圈配置测试】");
        System.out.println("------------------------------");

        test("构造函数", () -> {
            SealCircle circle = new SealCircle(3, 140, 100);
            assert circle.getLineSize() == 3 : "线宽应为3";
            assert circle.getWidth() == 140 : "宽度应为140";
            assert circle.getHeight() == 100 : "高度应为100";
        });

        test("圆形(宽高相等)", () -> {
            SealCircle circle = new SealCircle(3, 100, 100);
            assert circle.getWidth() == circle.getHeight() : "圆形宽高应相等";
        });

        test("椭圆形(宽高不等)", () -> {
            SealCircle circle = new SealCircle(3, 140, 100);
            assert circle.getWidth() != circle.getHeight() : "椭圆宽高应不等";
            assert circle.getWidth() == 140 : "宽度应为140";
            assert circle.getHeight() == 100 : "高度应为100";
        });

        test("边界值 - 线宽", () -> {
            SealCircle circle1 = new SealCircle(1, 100, 100);
            assert circle1.getLineSize() == 1 : "最小线宽为1";

            SealCircle circle2 = new SealCircle(10, 100, 100);
            assert circle2.getLineSize() == 10 : "较大线宽应可设置";
        });

        test("边界值 - 宽高", () -> {
            SealCircle circle = new SealCircle(3, 1, 1);
            assert circle.getWidth() == 1 : "最小宽度为1";
            assert circle.getHeight() == 1 : "最小高度为1";
        });
    }

    private static void runSealConfigurationTests() {
        System.out.println("\n【SealConfiguration 印章配置测试】");
        System.out.println("------------------------------");

        test("默认构造函数", () -> {
            SealConfiguration config = new SealConfiguration();
            assert config.getMainFont() == null : "默认主字体应为null";
            assert config.getBackgroudColor().equals(Color.RED) : "默认背景色应为红色";
            assert config.getImageSize() == 300 : "默认图片尺寸应为300";
        });

        test("设置主字体", () -> {
            SealConfiguration config = new SealConfiguration();
            SealFont font = new SealFont("主文字");
            config.setMainFont(font);
            assert config.getMainFont() == font : "主字体应设置成功";
        });

        test("设置背景色", () -> {
            SealConfiguration config = new SealConfiguration();
            config.setBackgroudColor(Color.BLUE);
            assert config.getBackgroudColor().equals(Color.BLUE) : "背景色应变为蓝色";
        });

        test("设置图片尺寸", () -> {
            SealConfiguration config = new SealConfiguration();
            config.setImageSize(500);
            assert config.getImageSize() == 500 : "图片尺寸应为500";
        });

        test("链式调用", () -> {
            SealFont mainFont = new SealFont("主文字").setFontFamily("楷体").setFontSize(25);
            SealCircle borderCircle = new SealCircle(3, 140, 140);

            SealConfiguration config = new SealConfiguration()
                    .setMainFont(mainFont)
                    .setBorderCircle(borderCircle)
                    .setBackgroudColor(Color.BLUE)
                    .setImageSize(400);

            assert config.getMainFont() == mainFont : "主字体应匹配";
            assert config.getBorderCircle() == borderCircle : "边框圆应匹配";
            assert config.getBackgroudColor().equals(Color.BLUE) : "背景色应匹配";
            assert config.getImageSize() == 400 : "图片尺寸应匹配";
        });

        test("完整公章配置", () -> {
            SealConfiguration config = new SealConfiguration();

            SealFont mainFont = new SealFont();
            mainFont.setFontText("有限公司专用章");
            mainFont.setFontFamily("楷体");
            mainFont.setFontSize(25);
            config.setMainFont(mainFont);

            config.setBorderCircle(new SealCircle(3, 140, 140));
            config.setBorderInnerCircle(new SealCircle(1, 135, 135));
            config.setInnerCircle(new SealCircle(2, 105, 105));

            assert config.getMainFont() != null : "主字体不应为空";
            assert "有限公司专用章".equals(config.getMainFont().getFontText()) : "文本应匹配";
            assert config.getBorderCircle() != null : "边框圆不应为空";
            assert config.getBorderInnerCircle() != null : "内边框圆不应为空";
            assert config.getInnerCircle() != null : "内圆不应为空";
        });
    }

    private static void runSealUtilTests() {
        System.out.println("\n【SealUtil 核心工具类测试】");
        System.out.println("------------------------------");

        test("生成公章图片", () -> {
            SealConfiguration config = createOfficialConfig();
            BufferedImage image = SealUtil.buildSeal(config);
            assert image != null : "生成的图片不应为空";
            assert image.getWidth() == 300 : "图片宽度应为300";
            assert image.getHeight() == 300 : "图片高度应为300";
        });

        test("生成私章图片 - 2字姓名", () -> {
            SealFont font = new SealFont();
            font.setFontText("李四");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);
            assert image != null : "生成的图片不应为空";
            assert image.getWidth() == 300 : "图片宽度应为300";
            assert image.getHeight() == 300 : "图片高度应为300";
        });

        test("生成私章图片 - 2字姓名带追加字", () -> {
            SealFont font = new SealFont();
            font.setFontText("王五");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, "印");
            assert image != null : "生成的图片不应为空";
            assert image.getWidth() == 300 : "图片宽度应为300";
            assert image.getHeight() == 300 : "图片高度应为300";
        });

        test("生成私章图片 - 3字姓名", () -> {
            SealFont font = new SealFont();
            font.setFontText("诸葛亮");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);
            assert image != null : "生成的图片不应为空";
        });

        test("生成私章图片 - 4字姓名", () -> {
            SealFont font = new SealFont();
            font.setFontText("诸葛孔明");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            BufferedImage image = SealUtil.buildPersonSeal(300, 16, font, null);
            assert image != null : "生成的图片不应为空";
        });

        test("生成图片字节数组", () -> {
            SealConfiguration config = createOfficialConfig();
            BufferedImage image = SealUtil.buildSeal(config);
            byte[] bytes = SealUtil.buildBytes(image);
            assert bytes != null : "字节数组不应为空";
            assert bytes.length > 0 : "字节数组长度应大于0";
        });

        test("生成公章并保存到文件", () -> {
            Path tempDir = Files.createTempDirectory("seal_test");
            String filePath = tempDir.resolve("test_seal.png").toString();

            SealConfiguration config = createOfficialConfig();
            SealUtil.buildAndStoreSeal(config, filePath);

            File file = new File(filePath);
            assert file.exists() : "文件应该存在";
            assert file.length() > 0 : "文件大小应大于0";

            // 清理
            file.delete();
            Files.delete(tempDir);
        });

        test("异常处理 - 1字姓名", () -> {
            SealFont font = new SealFont();
            font.setFontText("张");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            try {
                SealUtil.buildPersonSeal(300, 16, font, null);
                assert false : "应该抛出异常";
            } catch (Exception e) {
                assert e.getMessage().contains("illegal") : "异常消息应包含illegal";
            }
        });

        test("异常处理 - 5字姓名", () -> {
            SealFont font = new SealFont();
            font.setFontText("诸葛孔明亮");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            try {
                SealUtil.buildPersonSeal(300, 16, font, null);
                assert false : "应该抛出异常";
            } catch (Exception e) {
                assert e.getMessage().contains("illegal") : "异常消息应包含illegal";
            }
        });

        test("异常处理 - 缺少边框圆配置", () -> {
            SealConfiguration config = new SealConfiguration();
            config.setMainFont(new SealFont("测试"));
            config.setImageSize(300);
            // 不设置borderCircle

            try {
                SealUtil.buildSeal(config);
                assert false : "应该抛出异常";
            } catch (Exception e) {
                assert e.getMessage().contains("BorderCircle") : "异常消息应包含BorderCircle";
            }
        });

        test("不同尺寸私章生成", () -> {
            SealFont font = new SealFont();
            font.setFontText("测试");
            font.setFontFamily("楷体");
            font.setFontSize(120);
            font.setBold(true);

            int[] sizes = {100, 200, 300, 400};
            for (int size : sizes) {
                BufferedImage image = SealUtil.buildPersonSeal(size, 16, font, "印");
                assert image != null : size + "尺寸的图片不应为空";
                assert image.getWidth() == size : size + "尺寸的图片宽度应匹配";
                assert image.getHeight() == size : size + "尺寸的图片高度应匹配";
            }
        });

        test("不同颜色公章生成", () -> {
            Color[] colors = {Color.RED, Color.BLUE, Color.BLACK};

            for (Color color : colors) {
                SealConfiguration config = new SealConfiguration();
                config.setMainFont(new SealFont("测试").setFontFamily("楷体").setFontSize(25));
                config.setImageSize(300);
                config.setBackgroudColor(color);
                config.setBorderCircle(new SealCircle(3, 140, 140));

                BufferedImage image = SealUtil.buildSeal(config);
                assert image != null : color.toString() + "颜色的图片不应为空";
            }
        });
    }

    private static SealConfiguration createOfficialConfig() {
        SealConfiguration config = new SealConfiguration();

        SealFont mainFont = new SealFont();
        mainFont.setFontText("测试专用章");
        mainFont.setFontFamily("楷体");
        mainFont.setFontSize(25);
        mainFont.setFontSpace(12.0);
        mainFont.setBold(true);
        mainFont.setMarginSize(10);
        config.setMainFont(mainFont);

        config.setImageSize(300);
        config.setBackgroudColor(Color.RED);
        config.setBorderCircle(new SealCircle(3, 140, 100));
        config.setBorderInnerCircle(new SealCircle(1, 135, 95));
        config.setInnerCircle(new SealCircle(2, 85, 45));

        return config;
    }

    private static void test(String testName, TestRunnable runnable) {
        testCount++;
        try {
            runnable.run();
            passCount++;
            System.out.println("  ✓ " + testName);
        } catch (AssertionError e) {
            failCount++;
            System.out.println("  ✗ " + testName + " - " + e.getMessage());
        } catch (Exception e) {
            failCount++;
            System.out.println("  ✗ " + testName + " - 异常: " + e.getMessage());
        }
    }

    @FunctionalInterface
    interface TestRunnable {
        void run() throws Exception;
    }
}
