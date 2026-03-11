package cn.localhost01.seal.watermark;

import java.io.*;
import java.util.prefs.Preferences;

/**
 * @Description: 水印配置持久化存储类
 * @Author Assistant
 * @Date: Created in 2026-03-11
 */
public class WatermarkStorage {
    
    /**
     * 存储节点名称
     */
    private static final String PREFERENCES_NODE = "cn.localhost01.seal.watermark";
    
    /**
     * 配置键名
     */
    private static final String KEY_OPACITY = "opacity";
    private static final String KEY_HORIZONTAL_GAP = "horizontalGap";
    private static final String KEY_VERTICAL_GAP = "verticalGap";
    private static final String KEY_TEXT = "text";
    private static final String KEY_FONT_FAMILY = "fontFamily";
    private static final String KEY_FONT_SIZE = "fontSize";
    private static final String KEY_BOLD = "bold";
    private static final String KEY_COLOR_R = "colorR";
    private static final String KEY_COLOR_G = "colorG";
    private static final String KEY_COLOR_B = "colorB";
    private static final String KEY_ROTATION = "rotation";
    private static final String KEY_POSITION = "position";
    private static final String KEY_MARGIN_X = "marginX";
    private static final String KEY_MARGIN_Y = "marginY";
    private static final String KEY_USE_IMAGE = "useImage";
    private static final String KEY_IMAGE_PATH = "imagePath";
    private static final String KEY_IMAGE_SCALE = "imageScale";
    
    private Preferences preferences;
    
    public WatermarkStorage() {
        this.preferences = Preferences.userRoot().node(PREFERENCES_NODE);
    }
    
    /**
     * 保存水印配置
     * @param config 水印配置
     */
    public void saveConfiguration(WatermarkConfiguration config) {
        if (config == null) {
            return;
        }
        
        preferences.putFloat(KEY_OPACITY, config.getOpacity());
        preferences.putInt(KEY_HORIZONTAL_GAP, config.getHorizontalGap());
        preferences.putInt(KEY_VERTICAL_GAP, config.getVerticalGap());
        preferences.put(KEY_TEXT, config.getText());
        preferences.put(KEY_FONT_FAMILY, config.getFontFamily());
        preferences.putInt(KEY_FONT_SIZE, config.getFontSize());
        preferences.putBoolean(KEY_BOLD, config.isBold());
        
        java.awt.Color color = config.getColor();
        if (color != null) {
            preferences.putInt(KEY_COLOR_R, color.getRed());
            preferences.putInt(KEY_COLOR_G, color.getGreen());
            preferences.putInt(KEY_COLOR_B, color.getBlue());
        }
        
        preferences.putDouble(KEY_ROTATION, config.getRotation());
        preferences.put(KEY_POSITION, config.getPosition().getCode());
        preferences.putInt(KEY_MARGIN_X, config.getMarginX());
        preferences.putInt(KEY_MARGIN_Y, config.getMarginY());
        preferences.putBoolean(KEY_USE_IMAGE, config.isUseImage());
        preferences.put(KEY_IMAGE_PATH, config.getImagePath() != null ? config.getImagePath() : "");
        preferences.putFloat(KEY_IMAGE_SCALE, config.getImageScale());
        
        try {
            preferences.flush();
        } catch (Exception e) {
            System.err.println("保存水印配置失败: " + e.getMessage());
        }
    }
    
    /**
     * 加载水印配置
     * @return 水印配置
     */
    public WatermarkConfiguration loadConfiguration() {
        WatermarkConfiguration config = new WatermarkConfiguration();
        
        config.setOpacity(preferences.getFloat(KEY_OPACITY, WatermarkConfiguration.DEFAULT_OPACITY));
        config.setHorizontalGap(preferences.getInt(KEY_HORIZONTAL_GAP, WatermarkConfiguration.DEFAULT_HORIZONTAL_GAP));
        config.setVerticalGap(preferences.getInt(KEY_VERTICAL_GAP, WatermarkConfiguration.DEFAULT_VERTICAL_GAP));
        config.setText(preferences.get(KEY_TEXT, "水印文本"));
        config.setFontFamily(preferences.get(KEY_FONT_FAMILY, WatermarkConfiguration.DEFAULT_FONT_FAMILY));
        config.setFontSize(preferences.getInt(KEY_FONT_SIZE, WatermarkConfiguration.DEFAULT_FONT_SIZE));
        config.setBold(preferences.getBoolean(KEY_BOLD, false));
        
        int r = preferences.getInt(KEY_COLOR_R, WatermarkConfiguration.DEFAULT_COLOR.getRed());
        int g = preferences.getInt(KEY_COLOR_G, WatermarkConfiguration.DEFAULT_COLOR.getGreen());
        int b = preferences.getInt(KEY_COLOR_B, WatermarkConfiguration.DEFAULT_COLOR.getBlue());
        config.setColor(new java.awt.Color(r, g, b));
        
        config.setRotation(preferences.getDouble(KEY_ROTATION, WatermarkConfiguration.DEFAULT_ROTATION));
        config.setPosition(WatermarkPosition.fromCode(preferences.get(KEY_POSITION, WatermarkPosition.TILE.getCode())));
        config.setMarginX(preferences.getInt(KEY_MARGIN_X, 20));
        config.setMarginY(preferences.getInt(KEY_MARGIN_Y, 20));
        config.setUseImage(preferences.getBoolean(KEY_USE_IMAGE, false));
        config.setImagePath(preferences.get(KEY_IMAGE_PATH, ""));
        config.setImageScale(preferences.getFloat(KEY_IMAGE_SCALE, 1.0f));
        
        return config;
    }
    
    /**
     * 清除保存的配置
     */
    public void clearConfiguration() {
        try {
            preferences.clear();
            preferences.flush();
        } catch (Exception e) {
            System.err.println("清除水印配置失败: " + e.getMessage());
        }
    }
    
    /**
     * 导出配置到文件
     * @param config 配置
     * @param filePath 文件路径
     * @throws IOException IO异常
     */
    public void exportConfiguration(WatermarkConfiguration config, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(config);
        }
    }
    
    /**
     * 从文件导入配置
     * @param filePath 文件路径
     * @return 配置
     * @throws IOException IO异常
     * @throws ClassNotFoundException 类找不到异常
     */
    public WatermarkConfiguration importConfiguration(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return (WatermarkConfiguration) ois.readObject();
        }
    }
    
    /**
     * 保存配置到文件（JSON格式）
     * @param config 配置
     * @param filePath 文件路径
     * @throws IOException IO异常
     */
    public void exportConfigurationAsJson(WatermarkConfiguration config, String filePath) throws IOException {
        // 确保父目录存在
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"opacity\": ").append(config.getOpacity()).append(",\n");
        json.append("  \"horizontalGap\": ").append(config.getHorizontalGap()).append(",\n");
        json.append("  \"verticalGap\": ").append(config.getVerticalGap()).append(",\n");
        json.append("  \"text\": \"").append(escapeJson(config.getText())).append("\",\n");
        json.append("  \"fontFamily\": \"").append(config.getFontFamily()).append("\",\n");
        json.append("  \"fontSize\": ").append(config.getFontSize()).append(",\n");
        json.append("  \"bold\": ").append(config.isBold()).append(",\n");
        json.append("  \"color\": {\n");
        json.append("    \"r\": ").append(config.getColor().getRed()).append(",\n");
        json.append("    \"g\": ").append(config.getColor().getGreen()).append(",\n");
        json.append("    \"b\": ").append(config.getColor().getBlue()).append("\n");
        json.append("  },\n");
        json.append("  \"rotation\": ").append(config.getRotation()).append(",\n");
        json.append("  \"position\": \"").append(config.getPosition().getCode()).append("\",\n");
        json.append("  \"marginX\": ").append(config.getMarginX()).append(",\n");
        json.append("  \"marginY\": ").append(config.getMarginY()).append(",\n");
        json.append("  \"useImage\": ").append(config.isUseImage()).append(",\n");
        json.append("  \"imagePath\": \"").append(config.getImagePath() != null ? escapeJson(config.getImagePath()) : "").append("\",\n");
        json.append("  \"imageScale\": ").append(config.getImageScale()).append("\n");
        json.append("}");
        
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(json.toString());
        }
    }
    
    /**
     * 从JSON文件导入配置
     * @param filePath 文件路径
     * @return 配置
     * @throws IOException IO异常
     */
    public WatermarkConfiguration importConfigurationFromJson(String filePath) throws IOException {
        StringBuilder json = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }
        }
        
        String jsonStr = json.toString();
        WatermarkConfiguration config = new WatermarkConfiguration();
        
        config.setOpacity(parseFloat(jsonStr, "opacity", WatermarkConfiguration.DEFAULT_OPACITY));
        config.setHorizontalGap(parseInt(jsonStr, "horizontalGap", WatermarkConfiguration.DEFAULT_HORIZONTAL_GAP));
        config.setVerticalGap(parseInt(jsonStr, "verticalGap", WatermarkConfiguration.DEFAULT_VERTICAL_GAP));
        config.setText(parseString(jsonStr, "text", "水印文本"));
        config.setFontFamily(parseString(jsonStr, "fontFamily", WatermarkConfiguration.DEFAULT_FONT_FAMILY));
        config.setFontSize(parseInt(jsonStr, "fontSize", WatermarkConfiguration.DEFAULT_FONT_SIZE));
        config.setBold(parseBoolean(jsonStr, "bold", false));
        
        int r = parseIntInObject(jsonStr, "color", "r", WatermarkConfiguration.DEFAULT_COLOR.getRed());
        int g = parseIntInObject(jsonStr, "color", "g", WatermarkConfiguration.DEFAULT_COLOR.getGreen());
        int b = parseIntInObject(jsonStr, "color", "b", WatermarkConfiguration.DEFAULT_COLOR.getBlue());
        config.setColor(new java.awt.Color(r, g, b));
        
        config.setRotation(parseDouble(jsonStr, "rotation", WatermarkConfiguration.DEFAULT_ROTATION));
        config.setPosition(WatermarkPosition.fromCode(parseString(jsonStr, "position", WatermarkPosition.TILE.getCode())));
        config.setMarginX(parseInt(jsonStr, "marginX", 20));
        config.setMarginY(parseInt(jsonStr, "marginY", 20));
        config.setUseImage(parseBoolean(jsonStr, "useImage", false));
        config.setImagePath(parseString(jsonStr, "imagePath", ""));
        config.setImageScale(parseFloat(jsonStr, "imageScale", 1.0f));
        
        return config;
    }
    
    // ==================== JSON解析辅助方法 ====================
    
    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
    
    private float parseFloat(String json, String key, float defaultValue) {
        String pattern = "\"" + key + "\"\\s*:\\s*([0-9.]+)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            try {
                return Float.parseFloat(m.group(1));
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
    
    private int parseInt(String json, String key, int defaultValue) {
        String pattern = "\"" + key + "\"\\s*:\\s*(-?[0-9]+)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            try {
                return Integer.parseInt(m.group(1));
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
    
    private double parseDouble(String json, String key, double defaultValue) {
        String pattern = "\"" + key + "\"\\s*:\\s*([0-9.-]+)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            try {
                return Double.parseDouble(m.group(1));
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
    
    private boolean parseBoolean(String json, String key, boolean defaultValue) {
        String pattern = "\"" + key + "\"\\s*:\\s*(true|false)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return Boolean.parseBoolean(m.group(1));
        }
        return defaultValue;
    }
    
    private String parseString(String json, String key, String defaultValue) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"([^\"]*)\"";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        return defaultValue;
    }
    
    private int parseIntInObject(String json, String objectKey, String fieldKey, int defaultValue) {
        String pattern = "\"" + objectKey + "\"\\s*:\\s*\\{[^}]*\"" + fieldKey + "\"\\s*:\\s*(-?[0-9]+)";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            try {
                return Integer.parseInt(m.group(1));
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
}
