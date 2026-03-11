package cn.localhost01.seal.configuration;

import java.awt.*;

public class WatermarkConfiguration implements Cloneable {

    private String text = "WATERMARK";
    private String fontFamily = "宋体";
    private int fontSize = 36;
    private boolean bold = true;
    private Color color = Color.GRAY;
    private float alpha = 0.3f;
    private WatermarkPosition position = WatermarkPosition.TILE;
    private int horizontalSpacing = 150;
    private int verticalSpacing = 100;
    private int rotationDegrees = -30;
    private int marginX = 20;
    private int marginY = 20;

    public WatermarkConfiguration() {
    }

    public WatermarkConfiguration(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public WatermarkConfiguration setText(String text) {
        this.text = text;
        return this;
    }

    public String getFontFamily() {
        return fontFamily;
    }

    public WatermarkConfiguration setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
        return this;
    }

    public int getFontSize() {
        return fontSize;
    }

    public WatermarkConfiguration setFontSize(int fontSize) {
        this.fontSize = fontSize;
        return this;
    }

    public boolean isBold() {
        return bold;
    }

    public WatermarkConfiguration setBold(boolean bold) {
        this.bold = bold;
        return this;
    }

    public Color getColor() {
        return color;
    }

    public WatermarkConfiguration setColor(Color color) {
        this.color = color;
        return this;
    }

    public float getAlpha() {
        return alpha;
    }

    public WatermarkConfiguration setAlpha(float alpha) {
        if (alpha < 0.0f) {
            this.alpha = 0.0f;
        } else if (alpha > 1.0f) {
            this.alpha = 1.0f;
        } else {
            this.alpha = alpha;
        }
        return this;
    }

    public WatermarkPosition getPosition() {
        return position;
    }

    public WatermarkConfiguration setPosition(WatermarkPosition position) {
        this.position = position;
        return this;
    }

    public int getHorizontalSpacing() {
        return horizontalSpacing;
    }

    public WatermarkConfiguration setHorizontalSpacing(int horizontalSpacing) {
        this.horizontalSpacing = horizontalSpacing;
        return this;
    }

    public int getVerticalSpacing() {
        return verticalSpacing;
    }

    public WatermarkConfiguration setVerticalSpacing(int verticalSpacing) {
        this.verticalSpacing = verticalSpacing;
        return this;
    }

    public int getRotationDegrees() {
        return rotationDegrees;
    }

    public WatermarkConfiguration setRotationDegrees(int rotationDegrees) {
        this.rotationDegrees = rotationDegrees;
        return this;
    }

    public int getMarginX() {
        return marginX;
    }

    public WatermarkConfiguration setMarginX(int marginX) {
        this.marginX = marginX;
        return this;
    }

    public int getMarginY() {
        return marginY;
    }

    public WatermarkConfiguration setMarginY(int marginY) {
        this.marginY = marginY;
        return this;
    }

    @Override
    public WatermarkConfiguration clone() {
        try {
            WatermarkConfiguration cloned = (WatermarkConfiguration) super.clone();
            cloned.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }

    @Override
    public String toString() {
        return "WatermarkConfiguration{" +
                "text='" + text + '\'' +
                ", fontFamily='" + fontFamily + '\'' +
                ", fontSize=" + fontSize +
                ", bold=" + bold +
                ", color=" + color +
                ", alpha=" + alpha +
                ", position=" + position +
                ", horizontalSpacing=" + horizontalSpacing +
                ", verticalSpacing=" + verticalSpacing +
                ", rotationDegrees=" + rotationDegrees +
                ", marginX=" + marginX +
                ", marginY=" + marginY +
                '}';
    }
}
