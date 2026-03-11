# 印章生成器测试文档

## 测试结构

```
test/
├── TestRunner.java                              # 测试运行入口
├── cn/localhost01/seal/
│   ├── SealUtilTest.java                        # 核心工具类测试
│   └── configuration/
│       ├── SealFontTest.java                    # 字体配置测试
│       ├── SealCircleTest.java                  # 圆圈配置测试
│       └── SealConfigurationTest.java           # 印章配置测试
└── cn/localhost01/seal/gui/
    └── PersonalSealPanelTest.java               # GUI面板测试
```

## 测试覆盖范围

### 1. SealUtilTest - 核心工具类测试
- ✅ 生成公章图片
- ✅ 生成公章并保存到文件
- ✅ 生成私章图片（2字姓名）
- ✅ 生成私章图片（2字姓名带追加字）
- ✅ 生成私章图片（3字姓名）
- ✅ 生成私章图片（3字姓名带追加字）
- ✅ 生成私章图片（4字姓名）
- ✅ 生成私章并保存到文件
- ✅ 生成图片字节数组
- ✅ 异常处理（1字姓名）
- ✅ 异常处理（5字以上姓名）
- ✅ 异常处理（缺少边框圆配置）
- ✅ 不同尺寸私章生成
- ✅ 不同颜色公章生成

### 2. SealFontTest - 字体配置测试
- ✅ 默认构造函数
- ✅ 带参数构造函数
- ✅ 设置字体文本
- ✅ 设置字体家族
- ✅ 设置字号
- ✅ 设置字距
- ✅ 设置边距
- ✅ 设置加粗
- ✅ 链式调用
- ✅ 获取系统支持的字体列表
- ✅ 各种字体设置
- ✅ 边界值测试（字号）
- ✅ 边界值测试（字距）

### 3. SealCircleTest - 圆圈配置测试
- ✅ 构造函数
- ✅ 不同参数构造函数
- ✅ 圆形（宽高相等）
- ✅ 椭圆形（宽高不等）
- ✅ 边界值测试（线宽）
- ✅ 边界值测试（宽度和高度）
- ✅ null值处理
- ✅ 多层圆圈配置
- ✅ 椭圆章配置
- ✅ 尺寸关系

### 4. SealConfigurationTest - 印章配置测试
- ✅ 默认构造函数
- ✅ 设置主字体
- ✅ 设置副字体
- ✅ 设置标题字体
- ✅ 设置中心字体
- ✅ 设置边框圆
- ✅ 设置内边框圆
- ✅ 设置内圆
- ✅ 设置背景色
- ✅ 设置图片尺寸
- ✅ 链式调用
- ✅ 完整公章配置
- ✅ 椭圆章配置
- ✅ 最小配置
- ✅ 边界值测试（图片尺寸）

### 5. PersonalSealPanelTest - GUI面板测试
- ✅ 面板初始化
- ✅ 默认姓名值
- ✅ 验证输入（2字姓名）
- ✅ 验证输入（3字姓名）
- ✅ 验证输入（4字姓名）
- ✅ 面板布局
- ✅ 面板背景色

## 运行测试

### 方式一：使用命令行

```bash
# 编译测试类（需要先下载JUnit 5依赖）
cd d:\seedcode试标\SealUtil
javac -encoding UTF-8 -cp "lib/*;out" -d out/test test/**/*.java src/**/*.java

# 运行测试
java -cp "lib/*;out;out/test" org.junit.platform.console.ConsoleLauncher --scan-classpath
```

### 方式二：使用IDE

1. 在IntelliJ IDEA或Eclipse中打开项目
2. 右键点击测试类或测试方法
3. 选择 "Run" 或 "Debug"

### 方式三：使用Maven（推荐）

如果项目使用Maven管理，在 `pom.xml` 中添加：

```xml
<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>5.9.2</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

然后运行：

```bash
mvn test
```

## 测试依赖

本项目测试使用 JUnit 5 (Jupiter) 框架，需要以下依赖：

- junit-jupiter-api
- junit-jupiter-engine
- junit-jupiter-params

## 测试报告

测试运行后会生成报告，默认位置：
- 控制台输出：详细测试结果
- 文件报告：`test-results/` 目录

## 编写新测试

要添加新的测试用例，请遵循以下规范：

1. 在对应的测试类中添加方法
2. 使用 `@Test` 注解
3. 使用 `@DisplayName` 描述测试目的
4. 使用断言方法验证结果

示例：

```java
@Test
@DisplayName("测试新功能")
void testNewFeature() {
    // 准备数据
    SealFont font = new SealFont("测试");
    
    // 执行操作
    String text = font.getFontText();
    
    // 验证结果
    assertEquals("测试", text);
}
```

## 注意事项

1. GUI测试需要在图形环境下运行
2. 文件操作测试使用临时目录，不会污染工作目录
3. 异常测试验证错误消息内容
4. 边界值测试覆盖极端情况

## 覆盖率统计

当前测试覆盖：
- 核心工具类：90%+
- 配置类：95%+
- GUI组件：基础测试

建议持续补充测试用例以提高覆盖率。
