# 水印功能模块 API 文档

## 目录
1. [概述](#概述)
2. [快速开始](#快速开始)
3. [核心类说明](#核心类说明)
4. [API 详细说明](#api-详细说明)
5. [使用示例](#使用示例)
6. [配置持久化](#配置持久化)
7. [单元测试](#单元测试)

---

## 概述

水印功能模块是一个完整的Java图像水印解决方案，支持文字水印和图片水印，提供丰富的配置选项包括透明度、密度、位置控制等。

### 功能特性
- ✅ 文字水印和图片水印支持
- ✅ 透明度调节 (0.0 - 1.0)
- ✅ 密度控制 (横向/纵向间距)
- ✅ 8种位置模式 (平铺、四角、居中、上下居中)
- ✅ 字体样式自定义 (字体、大小、颜色、加粗)
- ✅ 旋转角度设置
- ✅ 配置持久化存储
- ✅ 批量处理支持
- ✅ 预览功能

---

## 快速开始

### 1. 添加文字水印

```java
import cn.localhost01.seal.watermark.*;
import java.awt.image.BufferedImage;

// 创建配置
WatermarkConfiguration config = new WatermarkConfiguration();
config.setText("机密文件");
config.setOpacity(0.3f);
config.setPosition(WatermarkPosition.TILE);

// 加载图片
BufferedImage image = WatermarkUtil.loadImage("input.png");

// 添加水印
BufferedImage watermarked = WatermarkUtil.addTextWatermark(image, config);

// 保存结果
WatermarkUtil.saveImage(watermarked, "png", "output.png");
```

### 2. 使用 Builder 模式

```java
WatermarkConfiguration config = WatermarkConfiguration.builder()
        .text("版权所有")
        .opacity(0.4f)
        .fontSize(32)
        .fontFamily("楷体")
        .bold(true)
        .color(Color.RED)
        .rotation(30.0)
        .position(WatermarkPosition.CENTER)
        .build();
```

---

## 核心类说明

### WatermarkConfiguration

水印配置类，包含所有水印参数设置。

| 属性 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| opacity | float | 0.3 | 透明度 (0.0-1.0) |
| horizontalGap | int | 100 | 横向间距(像素) |
| verticalGap | int | 100 | 纵向间距(像素) |
| text | String | "水印文本" | 水印文字内容 |
| fontFamily | String | "宋体" | 字体名称 |
| fontSize | int | 24 | 字体大小 |
| bold | boolean | false | 是否加粗 |
| color | Color | Color.GRAY | 字体颜色 |
| rotation | double | 30.0 | 旋转角度(度) |
| position | WatermarkPosition | TILE | 水印位置 |
| marginX | int | 20 | 水平边距 |
| marginY | int | 20 | 垂直边距 |
| useImage | boolean | false | 是否使用图片水印 |
| imagePath | String | null | 图片水印路径 |
| imageScale | float | 1.0 | 图片缩放比例 |

### WatermarkPosition

水印位置枚举。

| 枚举值 | 代码 | 说明 |
|--------|------|------|
| TILE | tile | 平铺模式 |
| TOP_LEFT | top-left | 左上角 |
| TOP_RIGHT | top-right | 右上角 |
| BOTTOM_LEFT | bottom-left | 左下角 |
| BOTTOM_RIGHT | bottom-right | 右下角 |
| CENTER | center | 居中 |
| TOP_CENTER | top-center | 顶部居中 |
| BOTTOM_CENTER | bottom-center | 底部居中 |

### WatermarkUtil

水印工具类，提供核心功能方法。

### WatermarkStorage

配置存储类，支持配置的保存、加载、导入导出。

---

## API 详细说明

### WatermarkUtil

#### addTextWatermark
```java
public static BufferedImage addTextWatermark(BufferedImage sourceImage, 
                                              WatermarkConfiguration config)
```
在图片上添加文字水印。

**参数：**
- `sourceImage` - 源图片
- `config` - 水印配置

**返回：**
- 添加水印后的图片

**示例：**
```java
BufferedImage result = WatermarkUtil.addTextWatermark(image, config);
```

---

#### addImageWatermark
```java
public static BufferedImage addImageWatermark(BufferedImage sourceImage,
                                               BufferedImage watermarkImage,
                                               WatermarkConfiguration config)
```
在图片上添加图片水印。

**参数：**
- `sourceImage` - 源图片
- `watermarkImage` - 水印图片
- `config` - 水印配置

**返回：**
- 添加水印后的图片

**示例：**
```java
BufferedImage watermark = WatermarkUtil.loadImage("watermark.png");
BufferedImage result = WatermarkUtil.addImageWatermark(image, watermark, config);
```

---

#### createWatermarkImage
```java
public static BufferedImage createWatermarkImage(WatermarkConfiguration config, 
                                                  int width, 
                                                  int height)
```
创建纯水印图片（透明背景）。

**参数：**
- `config` - 水印配置
- `width` - 图片宽度
- `height` - 图片高度

**返回：**
- 水印图片

**示例：**
```java
BufferedImage watermark = WatermarkUtil.createWatermarkImage(config, 800, 600);
```

---

#### batchAddWatermark
```java
public static List<BufferedImage> batchAddWatermark(List<BufferedImage> images, 
                                                     WatermarkConfiguration config)
```
批量添加水印。

**参数：**
- `images` - 图片列表
- `config` - 水印配置

**返回：**
- 添加水印后的图片列表

**示例：**
```java
List<BufferedImage> images = Arrays.asList(image1, image2, image3);
List<BufferedImage> results = WatermarkUtil.batchAddWatermark(images, config);
```

---

#### saveImage
```java
public static void saveImage(BufferedImage image, String format, String filePath) 
        throws IOException
```
保存图片到文件。

**参数：**
- `image` - 图片
- `format` - 格式 (png, jpg, bmp等)
- `filePath` - 文件路径

**示例：**
```java
WatermarkUtil.saveImage(result, "png", "output.png");
```

---

#### loadImage
```java
public static BufferedImage loadImage(String filePath) throws IOException
```
从文件加载图片。

**参数：**
- `filePath` - 文件路径

**返回：**
- BufferedImage对象

**示例：**
```java
BufferedImage image = WatermarkUtil.loadImage("input.png");
```

---

#### previewWatermark
```java
public static BufferedImage previewWatermark(BufferedImage sourceImage,
                                              WatermarkConfiguration config,
                                              int previewWidth)
```
预览水印效果（生成缩略图）。

**参数：**
- `sourceImage` - 源图片
- `config` - 水印配置
- `previewWidth` - 预览宽度

**返回：**
- 预览图片

**示例：**
```java
BufferedImage preview = WatermarkUtil.previewWatermark(image, config, 300);
```

---

### WatermarkStorage

#### saveConfiguration
```java
public void saveConfiguration(WatermarkConfiguration config)
```
保存水印配置到系统偏好设置。

**示例：**
```java
WatermarkStorage storage = new WatermarkStorage();
storage.saveConfiguration(config);
```

---

#### loadConfiguration
```java
public WatermarkConfiguration loadConfiguration()
```
从系统偏好设置加载水印配置。

**返回：**
- 水印配置对象

**示例：**
```java
WatermarkConfiguration config = storage.loadConfiguration();
```

---

#### exportConfiguration
```java
public void exportConfiguration(WatermarkConfiguration config, String filePath) 
        throws IOException
```
导出配置到文件（二进制格式）。

**示例：**
```java
storage.exportConfiguration(config, "config.dat");
```

---

#### importConfiguration
```java
public WatermarkConfiguration importConfiguration(String filePath) 
        throws IOException, ClassNotFoundException
```
从文件导入配置（二进制格式）。

**示例：**
```java
WatermarkConfiguration config = storage.importConfiguration("config.dat");
```

---

#### exportConfigurationAsJson
```java
public void exportConfigurationAsJson(WatermarkConfiguration config, String filePath) 
        throws IOException
```
导出配置到JSON文件。

**示例：**
```java
storage.exportConfigurationAsJson(config, "config.json");
```

---

#### importConfigurationFromJson
```java
public WatermarkConfiguration importConfigurationFromJson(String filePath) 
        throws IOException
```
从JSON文件导入配置。

**示例：**
```java
WatermarkConfiguration config = storage.importConfigurationFromJson("config.json");
```

---

## 使用示例

### 示例1：平铺文字水印

```java
import cn.localhost01.seal.watermark.*;
import java.awt.Color;
import java.awt.image.BufferedImage;

public class TiledWatermarkExample {
    public static void main(String[] args) throws Exception {
        // 加载图片
        BufferedImage image = WatermarkUtil.loadImage("document.png");
        
        // 创建配置
        WatermarkConfiguration config = WatermarkConfiguration.builder()
                .text("机密文件 - 禁止复制")
                .opacity(0.2f)
                .fontSize(20)
                .color(Color.LIGHT_GRAY)
                .rotation(30.0)
                .position(WatermarkPosition.TILE)
                .horizontalGap(150)
                .verticalGap(100)
                .build();
        
        // 添加水印
        BufferedImage result = WatermarkUtil.addTextWatermark(image, config);
        
        // 保存
        WatermarkUtil.saveImage(result, "png", "document_watermarked.png");
    }
}
```

### 示例2：角落水印

```java
// 右下角水印
WatermarkConfiguration config = new WatermarkConfiguration();
config.setText("© 2024 Company Name");
config.setOpacity(0.6f);
config.setFontSize(16);
config.setPosition(WatermarkPosition.BOTTOM_RIGHT);
config.setMarginX(30);
config.setMarginY(30);

BufferedImage result = WatermarkUtil.addTextWatermark(image, config);
```

### 示例3：图片水印

```java
// 加载源图片和水印图片
BufferedImage source = WatermarkUtil.loadImage("photo.jpg");
BufferedImage logo = WatermarkUtil.loadImage("logo.png");

// 配置
WatermarkConfiguration config = new WatermarkConfiguration();
config.setOpacity(0.5f);
config.setPosition(WatermarkPosition.BOTTOM_LEFT);
config.setImageScale(0.3f);  // 缩放为30%

// 添加图片水印
BufferedImage result = WatermarkUtil.addImageWatermark(source, logo, config);
```

### 示例4：批量处理

```java
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BatchWatermarkExample {
    public static void main(String[] args) throws Exception {
        WatermarkConfiguration config = new WatermarkConfiguration();
        config.setText("批量水印");
        config.setOpacity(0.3f);
        config.setPosition(WatermarkPosition.TILE);
        
        File[] files = new File("input").listFiles((dir, name) -> name.endsWith(".jpg"));
        List<BufferedImage> images = new ArrayList<>();
        
        for (File file : files) {
            images.add(WatermarkUtil.loadImage(file.getAbsolutePath()));
        }
        
        List<BufferedImage> results = WatermarkUtil.batchAddWatermark(images, config);
        
        for (int i = 0; i < results.size(); i++) {
            WatermarkUtil.saveImage(results.get(i), "jpg", "output/" + files[i].getName());
        }
    }
}
```

### 示例5：配置持久化

```java
public class PersistentConfigExample {
    public static void main(String[] args) throws Exception {
        WatermarkStorage storage = new WatermarkStorage();
        
        // 首次运行：创建并保存配置
        WatermarkConfiguration config = WatermarkConfiguration.builder()
                .text("我的水印")
                .opacity(0.4f)
                .fontSize(28)
                .color(Color.DARK_GRAY)
                .position(WatermarkPosition.CENTER)
                .build();
        
        storage.saveConfiguration(config);
        System.out.println("配置已保存");
        
        // 后续运行：直接加载配置
        WatermarkConfiguration savedConfig = storage.loadConfiguration();
        System.out.println("加载的配置: " + savedConfig.getText());
        
        // 导出配置备份
        storage.exportConfigurationAsJson(savedConfig, "watermark_backup.json");
    }
}
```

---

## 配置持久化

### 系统偏好设置存储

配置自动保存在系统偏好设置中，路径为：`cn.localhost01.seal.watermark`

- Windows: 注册表 `HKEY_CURRENT_USER\Software\JavaSoft\Prefs\cn\localhost01\seal\watermark`
- Linux: `~/.java/.userPrefs/cn/localhost01/seal/watermark/`
- macOS: `~/Library/Preferences/cn.localhost01.seal.watermark.plist`

### JSON 配置格式

```json
{
  "opacity": 0.3,
  "horizontalGap": 100,
  "verticalGap": 100,
  "text": "水印文本",
  "fontFamily": "宋体",
  "fontSize": 24,
  "bold": false,
  "color": {
    "r": 128,
    "g": 128,
    "b": 128
  },
  "rotation": 30.0,
  "position": "tile",
  "marginX": 20,
  "marginY": 20,
  "useImage": false,
  "imagePath": "",
  "imageScale": 1.0
}
```

---

## 单元测试

运行所有单元测试：

```bash
# 编译
cd d:\seedcode试标\SealUtil
javac -cp . src/cn/localhost01/seal/watermark/*.java

# 运行测试（需要JUnit）
javac -cp .:junit.jar test/cn/localhost01/seal/watermark/*.java
java -cp .:junit.jar:hamcrest.jar org.junit.runner.JUnitCore \
    cn.localhost01.seal.watermark.WatermarkConfigurationTest \
    cn.localhost01.seal.watermark.WatermarkPositionTest \
    cn.localhost01.seal.watermark.WatermarkUtilTest \
    cn.localhost01.seal.watermark.WatermarkStorageTest \
    cn.localhost01.seal.watermark.WatermarkIntegrationTest
```

### 测试覆盖范围

1. **WatermarkConfigurationTest** - 配置类测试
   - 默认值验证
   - 边界值测试
   - Builder模式测试
   - 克隆测试

2. **WatermarkPositionTest** - 位置枚举测试
   - 枚举值验证
   - fromCode方法测试

3. **WatermarkUtilTest** - 工具类测试
   - 文字水印测试
   - 图片水印测试
   - 所有位置模式测试
   - 保存加载测试
   - 预览功能测试

4. **WatermarkStorageTest** - 存储类测试
   - 保存加载测试
   - 导入导出测试
   - JSON格式测试

5. **WatermarkIntegrationTest** - 集成测试
   - 完整工作流程测试
   - 批量处理测试
   - 持久化测试

---

## 性能优化建议

1. **批量处理**：使用 `batchAddWatermark` 方法批量处理图片
2. **预览功能**：使用 `previewWatermark` 生成缩略图预览效果
3. **图片格式**：对于需要透明度的水印，建议使用PNG格式
4. **字体缓存**：重复使用的字体可以缓存以提高性能

---

## 兼容性说明

- **Java版本**：Java 8 及以上
- **操作系统**：Windows、Linux、macOS
- **图像格式**：支持所有Java ImageIO支持的格式（PNG、JPG、BMP、GIF等）

---

## 版本历史

| 版本 | 日期 | 说明 |
|------|------|------|
| 1.0.0 | 2026-03-11 | 初始版本，包含完整水印功能 |
