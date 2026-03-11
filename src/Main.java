import cn.localhost01.seal.SealUtil;
import cn.localhost01.seal.WatermarkUtil;
import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;
import cn.localhost01.seal.configuration.WatermarkConfiguration;
import cn.localhost01.seal.configuration.WatermarkPosition;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws Exception {
        System.out.println("========================================");
        System.out.println("    SealUtil - Seal & Watermark Demo    ");
        System.out.println("========================================\n");

        demoSeal();
        demoWatermark();
        runTests();
    }

    private static void demoSeal() throws Exception {
        System.out.println("【印章生成演示】");
        /**
         * 印章配置文件
         */
        SealConfiguration configuration = new SealConfiguration();

        /**
         * 主文字
         */
        SealFont mainFont = new SealFont();
        mainFont.setBold(true);
        mainFont.setFontFamily("楷体");
        mainFont.setMarginSize(10);
        /**************************************************/
        //mainFont.setFontText("欢乐无敌制图网淘宝店专用章");
        //mainFont.setFontSize(35);
        //mainFont.setFontSpace(35.0);
        /**************************************************/
        //mainFont.setFontText("ZHITUWANG CO.LTDECIDDO SH  NANNINGSHI");
        //mainFont.setFontSize(20);
        //mainFont.setFontSpace(15.0);
        /**************************************************/
        mainFont.setFontText("欢乐无敌制图网淘宝店专用章");
        mainFont.setFontSize(25);
        mainFont.setFontSpace(12.0);

        /**
         * 副文字
         */
        SealFont viceFont = new SealFont();
        viceFont.setBold(true);
        viceFont.setFontFamily("宋体");
        viceFont.setMarginSize(5);
        /**************************************************/
        //viceFont.setFontText("123456789012345");
        //viceFont.setFontSize(13);
        //viceFont.setFontSpace(12.0);
        /**************************************************/
        viceFont.setFontText("正版认证");
        viceFont.setFontSize(22);
        viceFont.setFontSpace(12.0);

        /**
         * 中心文字
         */
        SealFont centerFont = new SealFont();
        centerFont.setBold(true);
        centerFont.setFontFamily("宋体");
        /**************************************************/
        //centerFont.setFontText("★");
        //centerFont.setFontSize(100);
        /**************************************************/
        //centerFont.setFontText("淘宝欢乐\n制图网淘宝\n专用章");
        //centerFont.setFontSize(20);
        /**************************************************/
        //centerFont.setFontText("123456789012345");
        //centerFont.setFontSize(20);
        /**************************************************/
        centerFont.setFontText("发货专用");
        centerFont.setFontSize(25);

        /**
         * 抬头文字
         */
        SealFont titleFont = new SealFont();
        titleFont.setBold(true);
        titleFont.setFontFamily("宋体");
        titleFont.setFontSize(22);
        /**************************************************/
        //titleFont.setFontText("发货专用");
        //titleFont.setMarginSize(68);
        //titleFont.setFontSpace(10.0);
        /**************************************************/
        titleFont.setFontText("正版认证");
        titleFont.setMarginSize(68);
        titleFont.setMarginSize(27);

        /**
         * 添加主文字
         */
        configuration.setMainFont(mainFont);
        /**
         * 添加副文字
         */
        configuration.setViceFont(viceFont);
        /**
         * 添加中心文字
         */
        configuration.setCenterFont(centerFont);
        /**
         * 添加抬头文字
         */
        //configuration.setTitleFont(titleFont);

        /**
         * 图片大小
         */
        configuration.setImageSize(300);
        /**
         * 背景颜色
         */
        configuration.setBackgroudColor(Color.RED);
        /**
         * 边线粗细、半径
         */
        //configuration.setBorderCircle(new SealCircle(3, 140, 140));
        configuration.setBorderCircle(new SealCircle(3, 140, 100));
        /**
         * 内边线粗细、半径
         */
        //configuration.setBorderInnerCircle(new SealCircle(1, 135, 135));
        configuration.setBorderInnerCircle(new SealCircle(1, 135, 95));
        /**
         * 内环线粗细、半径
         */
        //configuration.setInnerCircle(new SealCircle(2, 105, 105));
        configuration.setInnerCircle(new SealCircle(2, 85, 45));

        String userHome = System.getProperty("user.home");
        String sealPath = userHome + File.separator + "Desktop" + File.separator + "公章.png";

        try {
            SealUtil.buildAndStoreSeal(configuration, sealPath);
            System.out.println("  ✓ 公章已生成: " + sealPath);
        } catch (IOException e) {
            System.out.println("  ✗ 公章生成失败: " + e.getMessage());
        }

        SealFont font = new SealFont();
        font.setFontSize(120).setBold(true).setFontText("诸葛孔明");
        String privateSealPath = userHome + File.separator + "Desktop" + File.separator + "私章.png";
        SealUtil.buildAndStorePersonSeal(300, 16, font, "印", privateSealPath);
        System.out.println("  ✓ 私章已生成: " + privateSealPath);

        System.out.println();
    }

    private static void demoWatermark() throws Exception {
        System.out.println("【水印功能演示】");

        String userHome = System.getProperty("user.home");
        String desktopPath = userHome + File.separator + "Desktop" + File.separator;

        BufferedImage testImage = createTestImage(800, 600, Color.WHITE);
        String testImagePath = desktopPath + "test_image.png";
        WatermarkUtil.storeImage(testImage, testImagePath);
        System.out.println("  ✓ 测试图片已创建: " + testImagePath);

        WatermarkConfiguration tileConfig = new WatermarkConfiguration("机密文件");
        tileConfig.setAlpha(0.3f);
        tileConfig.setPosition(WatermarkPosition.TILE);
        tileConfig.setHorizontalSpacing(180);
        tileConfig.setVerticalSpacing(120);
        tileConfig.setRotationDegrees(-25);
        tileConfig.setColor(Color.RED);
        tileConfig.setFontSize(40);

        String tileWatermarkPath = desktopPath + "watermark_tiled.png";
        WatermarkUtil.addWatermarkAndStore(testImagePath, tileWatermarkPath, tileConfig);
        System.out.println("  ✓ 平铺水印已生成: " + tileWatermarkPath);

        WatermarkConfiguration centerConfig = new WatermarkConfiguration("版权所有");
        centerConfig.setAlpha(0.5f);
        centerConfig.setPosition(WatermarkPosition.CENTER);
        centerConfig.setRotationDegrees(-30);
        centerConfig.setColor(Color.BLUE);
        centerConfig.setFontSize(60);

        String centerWatermarkPath = desktopPath + "watermark_center.png";
        WatermarkUtil.addWatermarkAndStore(testImagePath, centerWatermarkPath, centerConfig);
        System.out.println("  ✓ 中心水印已生成: " + centerWatermarkPath);

        WatermarkConfiguration cornerConfig = new WatermarkConfiguration("© 2024 Company");
        cornerConfig.setAlpha(0.6f);
        cornerConfig.setPosition(WatermarkPosition.BOTTOM_RIGHT);
        cornerConfig.setRotationDegrees(0);
        cornerConfig.setColor(Color.DARK_GRAY);
        cornerConfig.setFontSize(24);
        cornerConfig.setMarginX(20);
        cornerConfig.setMarginY(30);

        String cornerWatermarkPath = desktopPath + "watermark_corner.png";
        WatermarkUtil.addWatermarkAndStore(testImagePath, cornerWatermarkPath, cornerConfig);
        System.out.println("  ✓ 角落水印已生成: " + cornerWatermarkPath);

        String configPath = userHome + File.separator + ".watermark" + File.separator + "demo_config.properties";
        WatermarkUtil.saveConfiguration(tileConfig, configPath);
        System.out.println("  ✓ 配置已保存: " + configPath);

        WatermarkConfiguration loadedConfig = WatermarkUtil.loadConfiguration(configPath);
        System.out.println("  ✓ 配置已加载，文本: " + loadedConfig.getText());

        System.out.println();
    }

    private static void runTests() {
        System.out.println("【运行单元测试】\n");
        WatermarkUtilTest.main(new String[]{});
    }

    private static BufferedImage createTestImage(int width, int height, Color color) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setColor(color);
        g2d.fillRect(0, 0, width, height);

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.drawRect(10, 10, width - 20, height - 20);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("宋体", Font.BOLD, 24));
        g2d.drawString("测试图片 - Test Image", width / 2 - 100, height / 2);

        g2d.dispose();
        return image;
    }
}
