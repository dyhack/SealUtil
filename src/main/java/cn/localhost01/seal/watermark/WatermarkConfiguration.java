package cn.localhost01.seal.watermark;

import java.awt.*;
import java.io.Serializable;

/**
 * @Description: 水印配置类
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkConfiguration implements Serializable, Cloneable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 默认透明度 (0.3)
     */
    public static final float DEFAULT_OPACITY = 0.3f;
    
    /**
     * 默认横向间距 (100像素)
     */
    public static final int DEFAULT_HORIZONTAL_GAP = 100;
    
    /**
     * 默认纵向间距 (100像素)
     */
    public static final int DEFAULT_VERTICAL_GAP = 100;
    
    /**
     * 默认字体大小
     */
    public static final int DEFAULT_FONT_SIZE = 24;
    
    /**
     * 默认字体
     */
    public static final String DEFAULT_FONT_FAMILY = "宋体";
    
    /**
     * 默认颜色
     */
    public static final Color DEFAULT_COLOR = Color.GRAY;
    
    /**
     * 默认旋转角度 (30度)
     */
    public static final double DEFAULT_ROTATION = 30.0;
    
    // ==================== 透明度设置 ====================
    
    /**
     * 透明度 (0.0 - 1.0)
     */
    private float opacity = DEFAULT_OPACITY;
    
    // ==================== 密度设置 ====================
    
    /**
     * 横向间距 (像素)
     */
    private int horizontalGap = DEFAULT_HORIZONTAL_GAP;
    
    /**
     * 纵向间距 (像素)
     */
    private int verticalGap = DEFAULT_VERTICAL_GAP;
    
    // ==================== 水印内容配置 ====================
    
    /**
     * 水印文本内容
     */
    private String text = "水印文本";
    
    /**
     * 字体名称
     */
    private String fontFamily = DEFAULT_FONT_FAMILY;
    
    /**
     * 字体大小
     */
    private int fontSize = DEFAULT_FONT_SIZE;
    
    /**
     * 是否加粗
     */
    private boolean bold = false;
    
    /**
     * 字体颜色
     */
    private Color color = DEFAULT_COLOR;
    
    /**
     * 旋转角度 (度)
     */
    private double rotation = DEFAULT_ROTATION;
    
    // ==================== 位置控制 ====================
    
    /**
     * 水印位置
     */
    private WatermarkPosition position = WatermarkPosition.TILE;
    
    /**
     * 水平边距 (当使用角落位置时有效)
     */
    private int marginX = 20;
    
    /**
     * 垂直边距 (当使用角落位置时有效)
     */
    private int marginY = 20;
    
    // ==================== 图片水印配置 ====================
    
    /**
     * 是否使用图片水印
     */
    private boolean useImage = false;
    
    /**
     * 图片水印路径
     */
    private String imagePath;
    
    /**
     * 图片水印缩放比例
     */
    private float imageScale = 1.0f;
    
    // ==================== 构造方法 ====================
    
    public WatermarkConfiguration() {
    }
    
    public WatermarkConfiguration(String text) {
        this.text = text;
    }
    
    // ==================== Builder模式 ====================
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private WatermarkConfiguration config = new WatermarkConfiguration();
        
        public Builder opacity(float opacity) {
            config.setOpacity(opacity);
            return this;
        }
        
        public Builder horizontalGap(int gap) {
            config.setHorizontalGap(gap);
            return this;
        }
        
        public Builder verticalGap(int gap) {
            config.setVerticalGap(gap);
            return this;
        }
        
        public Builder text(String text) {
            config.setText(text);
            return this;
        }
        
        public Builder fontFamily(String fontFamily) {
            config.setFontFamily(fontFamily);
            return this;
        }
        
        public Builder fontSize(int fontSize) {
            config.setFontSize(fontSize);
            return this;
        }
        
        public Builder bold(boolean bold) {
            config.setBold(bold);
            return this;
        }
        
        public Builder color(Color color) {
            config.setColor(color);
            return this;
        }
        
        public Builder rotation(double rotation) {
            config.setRotation(rotation);
            return this;
        }
        
        public Builder position(WatermarkPosition position) {
            config.setPosition(position);
            return this;
        }
        
        public Builder marginX(int marginX) {
            config.setMarginX(marginX);
            return this;
        }
        
        public Builder marginY(int marginY) {
            config.setMarginY(marginY);
            return this;
        }
        
        public Builder useImage(boolean useImage) {
            config.setUseImage(useImage);
            return this;
        }
        
        public Builder imagePath(String imagePath) {
            config.setImagePath(imagePath);
            return this;
        }
        
        public Builder imageScale(float scale) {
            config.setImageScale(scale);
            return this;
        }
        
        public WatermarkConfiguration build() {
            try {
                return (WatermarkConfiguration) config.clone();
            } catch (CloneNotSupportedException e) {
                return config;
            }
        }
    }
    
    // ==================== Getter和Setter ====================
    
    public float getOpacity() {
        return opacity;
    }
    
    public void setOpacity(float opacity) {
        this.opacity = Math.max(0.0f, Math.min(1.0f, opacity));
    }
    
    public int getHorizontalGap() {
        return horizontalGap;
    }
    
    public void setHorizontalGap(int horizontalGap) {
        this.horizontalGap = Math.max(10, horizontalGap);
    }
    
    public int getVerticalGap() {
        return verticalGap;
    }
    
    public void setVerticalGap(int verticalGap) {
        this.verticalGap = Math.max(10, verticalGap);
    }
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text != null ? text : "";
    }
    
    public String getFontFamily() {
        return fontFamily;
    }
    
    public void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily != null ? fontFamily : DEFAULT_FONT_FAMILY;
    }
    
    public int getFontSize() {
        return fontSize;
    }
    
    public void setFontSize(int fontSize) {
        this.fontSize = Math.max(8, fontSize);
    }
    
    public boolean isBold() {
        return bold;
    }
    
    public void setBold(boolean bold) {
        this.bold = bold;
    }
    
    public Color getColor() {
        return color;
    }
    
    public void setColor(Color color) {
        this.color = color != null ? color : DEFAULT_COLOR;
    }
    
    public double getRotation() {
        return rotation;
    }
    
    public void setRotation(double rotation) {
        this.rotation = rotation;
    }
    
    public WatermarkPosition getPosition() {
        return position;
    }
    
    public void setPosition(WatermarkPosition position) {
        this.position = position != null ? position : WatermarkPosition.TILE;
    }
    
    public int getMarginX() {
        return marginX;
    }
    
    public void setMarginX(int marginX) {
        this.marginX = Math.max(0, marginX);
    }
    
    public int getMarginY() {
        return marginY;
    }
    
    public void setMarginY(int marginY) {
        this.marginY = Math.max(0, marginY);
    }
    
    public boolean isUseImage() {
        return useImage;
    }
    
    public void setUseImage(boolean useImage) {
        this.useImage = useImage;
    }
    
    public String getImagePath() {
        return imagePath;
    }
    
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    
    public float getImageScale() {
        return imageScale;
    }
    
    public void setImageScale(float imageScale) {
        this.imageScale = Math.max(0.1f, Math.min(5.0f, imageScale));
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException {
        WatermarkConfiguration cloned = (WatermarkConfiguration) super.clone();
        cloned.color = new Color(this.color.getRGB());
        return cloned;
    }
    
    @Override
    public String toString() {
        return "WatermarkConfiguration{" +
                "opacity=" + opacity +
                ", horizontalGap=" + horizontalGap +
                ", verticalGap=" + verticalGap +
                ", text='" + text + '\'' +
                ", fontFamily='" + fontFamily + '\'' +
                ", fontSize=" + fontSize +
                ", bold=" + bold +
                ", color=" + color +
                ", rotation=" + rotation +
                ", position=" + position +
                ", marginX=" + marginX +
                ", marginY=" + marginY +
                ", useImage=" + useImage +
                ", imagePath='" + imagePath + '\'' +
                ", imageScale=" + imageScale +
                '}';
    }
}
