package cn.localhost01.seal.watermark;

/**
 * @Description: 水印位置枚举
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public enum WatermarkPosition {
    /**
     * 平铺模式 - 水印在整个区域均匀分布
     */
    TILE("平铺", "tile"),
    
    /**
     * 左上角
     */
    TOP_LEFT("左上角", "top-left"),
    
    /**
     * 右上角
     */
    TOP_RIGHT("右上角", "top-right"),
    
    /**
     * 左下角
     */
    BOTTOM_LEFT("左下角", "bottom-left"),
    /**
     * 右下角
     */
    BOTTOM_RIGHT("右下角", "bottom-right"),
    
    /**
     * 居中
     */
    CENTER("居中", "center"),
    
    /**
     * 顶部居中
     */
    TOP_CENTER("顶部居中", "top-center"),
    
    /**
     * 底部居中
     */
    BOTTOM_CENTER("底部居中", "bottom-center");
    
    private final String displayName;
    private final String code;
    
    WatermarkPosition(String displayName, String code) {
        this.displayName = displayName;
        this.code = code;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getCode() {
        return code;
    }
    
    /**
     * 根据code获取枚举值
     * @param code 代码
     * @return 枚举值，找不到则返回TILE
     */
    public static WatermarkPosition fromCode(String code) {
        for (WatermarkPosition position : values()) {
            if (position.getCode().equalsIgnoreCase(code)) {
                return position;
            }
        }
        return TILE;
    }
}
