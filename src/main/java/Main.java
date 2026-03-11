import cn.localhost01.seal.SealUtil;
import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;
import cn.localhost01.seal.watermark.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws Exception {
        // 运行原有印章功能
        runSealDemo();
        
        // 运行水印功能演示
        runWatermarkDemo();
    }
    
    /**
     * 水印功能演示
     */
    private static void runWatermarkDemo() throws Exception {
        System.out.println("\n========== 水印功能演示 ==========\n");
        
        // 1. 为生成的公章添加水印
        System.out.println("1. 为公章添加水印...");
        
        // 加载生成的公章
        BufferedImage sealImage = WatermarkUtil.loadImage("D:\\公章.png");
        
        // 创建水印配置
        WatermarkConfiguration watermarkConfig = WatermarkConfiguration.builder()
                .text("样张")
                .opacity(0.4f)
                .fontSize(48)
                .fontFamily("楷体")
                .bold(true)
                .color(new Color(255, 0, 0, 180))
                .rotation(30.0)
                .position(WatermarkPosition.TILE)
                .horizontalGap(100)
                .verticalGap(80)
                .build();
        
        // 添加水印
        BufferedImage watermarkedSeal = WatermarkUtil.addTextWatermark(sealImage, watermarkConfig);
        WatermarkUtil.saveImage(watermarkedSeal, "png", "D:\\公章_水印.png");
        System.out.println("   已生成带水印的公章: D:\\公章_水印.png");
        
        // 2. 为私章添加角落水印
        System.out.println("\n2. 为私章添加角落水印...");
        
        BufferedImage personSealImage = WatermarkUtil.loadImage("D:\\私章.png");
        
        WatermarkConfiguration cornerWatermark = WatermarkConfiguration.builder()
                .text("© 2024")
                .opacity(0.6f)
                .fontSize(16)
                .color(Color.DARK_GRAY)
                .position(WatermarkPosition.BOTTOM_RIGHT)
                .marginX(10)
                .marginY(10)
                .build();
        
        BufferedImage watermarkedPersonSeal = WatermarkUtil.addTextWatermark(personSealImage, cornerWatermark);
        WatermarkUtil.saveImage(watermarkedPersonSeal, "png", "D:\\私章_水印.png");
        System.out.println("   已生成带水印的私章: D:\\私章_水印.png");
        
        // 3. 保存水印配置
        System.out.println("\n3. 保存水印配置...");
        WatermarkStorage storage = new WatermarkStorage();
        storage.saveConfiguration(watermarkConfig);
        System.out.println("   水印配置已保存到系统偏好设置");
        
        // 导出配置到JSON
        storage.exportConfigurationAsJson(watermarkConfig, "D:\\watermark_config.json");
        System.out.println("   水印配置已导出到: D:\\watermark_config.json");
        
        // 4. 创建纯水印图片
        System.out.println("\n4. 创建纯水印图片...");
        BufferedImage watermarkOnly = WatermarkUtil.createWatermarkImage(watermarkConfig, 400, 300);
        WatermarkUtil.saveImage(watermarkOnly, "png", "D:\\水印图片.png");
        System.out.println("   已生成纯水印图片: D:\\水印图片.png");
        
        System.out.println("\n========== 水印功能演示完成 ==========");
    }
    
    /**
     * 原有印章功能演示
     */
    private static void runSealDemo() throws Exception {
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

        //1.生成公章
        try {
            SealUtil.buildAndStoreSeal(configuration, "D:\\公章.png");
        } catch (IOException e) {
            e.printStackTrace();
        }

        //2.生成私章
        SealFont font = new SealFont();
        font.setFontSize(120).setBold(true).setFontText("诸葛孔明");
        SealUtil.buildAndStorePersonSeal(300, 16, font, "印", "D:\\私章.png");
        
        System.out.println("印章生成完成！");
        System.out.println("  - 公章: D:\\公章.png");
        System.out.println("  - 私章: D:\\私章.png");
    }

}
