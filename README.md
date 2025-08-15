# RDF序列化演示项目

基于Eclipse Lyo OSLC4J的RDF序列化和反序列化演示项目，支持ServiceProvider、Requirement和TestCase对象的处理，具备自动类型检测功能。

## 主要功能

- RDF/XML序列化和反序列化
- 支持多种OSLC对象类型（ServiceProvider、Requirement、TestCase）
- 自动类型检测和读取
- 命令行工具支持
- 泛型优化的序列化工具

## 技术栈

- Java 11+
- Maven 3.6+
- Eclipse Lyo OSLC4J 5.0.2
- Eclipse Lyo OSLC Domains 7.0.0.Alpha3

## 项目结构

```
rdf-test/
├── examples/                    # 示例RDF文件
├── scripts/                     # 运行脚本
├── src/main/java/org/eclipse/lyo/example/
│   ├── serializer/             # 序列化工具类
│   └── demo/                   # 演示程序
├── quick-start.bat            # 快速启动菜单
└── PROJECT-STRUCTURE.md       # 详细结构说明
```

## 快速开始

### 前置条件
- Java 11或更高版本
- Maven 3.6或更高版本

### 使用快速启动菜单（推荐）
```bash
.\quick-start.bat
```

### 直接运行演示
```bash
# 泛型演示（推荐）
.\scripts\run-generic-demo.bat

# 多类型文件读取演示
.\scripts\run-multi-type-demo.bat

# Map反序列化演示（新功能）
.\scripts\run-map-demo.bat

# 传统序列化演示
.\scripts\run-simple-serializer.bat
```

### 手动运行
```bash
# 编译和下载依赖
mvn clean compile dependency:copy-dependencies

# 运行泛型演示
java -cp "target/classes;target/dependency/*" org.eclipse.lyo.example.demo.GenericRdfDemo

# 运行文件读取演示
java -cp "target/classes;target/dependency/*" org.eclipse.lyo.example.demo.RdfFileReaderDemo examples\<文件名> <对象类型>
```

## 泛型优化特性

### 核心优势
- **代码复用**: 使用泛型统一处理多种OSLC对象类型
- **类型安全**: 编译时类型检查
- **易于扩展**: 添加新类型无需重复代码
- **向后兼容**: 保留原有API

### 使用示例
```java
// 泛型序列化
String rdfXml = GenericRdfSerializer.serializeToRdfXml(object, ObjectClass.class);

// 反序列化为Map<String, Object>
Map<String, Object> mapResult = GenericRdfSerializer.deserializeToMap(rdfXmlContent);
Map<String, Object> mapFromFile = GenericRdfSerializer.readFromFileAsMap("file.rdf");

// 泛型反序列化
ServiceProvider sp = GenericRdfSerializer.readFromFile("file.rdf", ServiceProvider.class);

// 自动类型检测
Object obj = GenericRdfSerializer.autoDetectAndRead("file.rdf");
```

## 主要组件

### 序列化工具 (org.eclipse.lyo.example.serializer)
- **GenericRdfSerializer**: 泛型序列化工具（推荐）
- **SimpleServiceProviderSerializer**: 传统序列化工具（已标记为deprecated）

### 演示程序 (org.eclipse.lyo.example.demo)
- **GenericRdfDemo**: 泛型工具类演示
- **RdfFileReaderDemo**: 命令行文件读取演示

### 示例文件 (examples/)
- ServiceProvider、Requirement、TestCase示例RDF文件
- 泛型演示生成的文件

## 开发指南

### 添加新的OSLC对象类型
1. 确保对象类有正确的OSLC注解
2. 使用GenericRdfSerializer的泛型方法
3. 在autoDetectAndRead方法中添加类型检测逻辑

### 自定义序列化选项
```java
// 自定义输出格式
GenericRdfSerializer.serializeToRdfXml(object, ObjectClass.class, customOptions);

// 批量处理
List<Object> objects = GenericRdfSerializer.readMultipleFromFile("file.rdf");
```

## 故障排除

### 常见问题
- **编译错误**: 确保Java 11+和Maven 3.6+
- **依赖问题**: 运行`mvn clean install`重新下载依赖
- **RDF解析错误**: 检查RDF文件格式和命名空间

### 调试模式
```bash
# 启用详细日志
java -Dorg.slf4j.simpleLogger.defaultLogLevel=debug -cp "target/classes;target/dependency/*" org.eclipse.lyo.example.demo.GenericRdfDemo
```

## 贡献指南

1. Fork项目
2. 创建功能分支
3. 提交更改
4. 创建Pull Request

## 许可证

本项目基于Eclipse Public License 2.0许可证开源。
