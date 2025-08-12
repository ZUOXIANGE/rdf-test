# Eclipse Lyo RDF 序列化示例

基于 Eclipse Lyo OSLC4J 库的 RDF 序列化和反序列化演示项目。

## 主要功能

- **RDF序列化**：将 ServiceProvider、Requirement、TestCase 对象序列化为 RDF/XML 格式
- **RDF反序列化**：从 RDF/XML 文件读取并反序列化为对象
- **自动类型检测**：自动识别 RDF 文件类型并选择合适的反序列化方法

## 技术栈

- Java 11+、Eclipse Lyo OSLC4J、Apache Jena、Maven

## 快速开始

**前提条件：** Java 11+、Maven 3.6+

### 运行方式

**使用脚本（推荐）：**
```bash
# Windows
run-simple-serializer.bat      # RDF序列化演示
run-reader-demo.bat            # RDF文件读取演示
run-multi-type-demo.bat        # 多类型RDF文件演示

# Linux/Mac
chmod +x run-simple-serializer.sh && ./run-simple-serializer.sh
```

**手动运行：**
```bash
mvn clean compile dependency:copy-dependencies

# RDF序列化演示
java -cp "target/classes:target/dependency/*" org.eclipse.lyo.example.SimpleServiceProviderSerializer

# RDF文件读取演示（支持 auto/serviceprovider/requirement/testcase）
java -cp "target/classes:target/dependency/*" org.eclipse.lyo.example.RdfFileReaderDemo <文件名> [类型]
```

## 输出示例

**序列化演示：** 生成 RDF/XML 格式的 ServiceProvider 对象
**读取演示：** 自动检测并解析 ServiceProvider、Requirement、TestCase 对象，显示详细信息

## 项目文件

### 主要源文件
- `SimpleServiceProviderSerializer.java` - RDF序列化和反序列化工具类
- `GenericRdfSerializer.java` - 泛型RDF序列化工具类（推荐使用）
- `RdfFileReaderDemo.java` - 命令行RDF文件读取演示
- `GenericRdfDemo.java` - 泛型工具类使用演示

### 示例RDF文件
- `sample-serviceprovider.rdf` - ServiceProvider示例
- `sample-requirement.rdf` - Requirement示例  
- `sample-testcase.rdf` - TestCase示例

## 泛型优化

项目已使用泛型方法优化了相似度高的序列化/反序列化代码：

### 优化前的问题
- 每种对象类型都有重复的序列化/反序列化方法
- 代码冗余，维护困难
- 添加新类型需要重复编写相似代码

### 优化后的优势
- 使用泛型统一处理多种OSLC对象类型
- 代码复用，减少重复
- 类型安全，编译时检查
- 易于扩展新的对象类型

### 泛型工具类使用示例

```java
// 序列化任意OSLC对象
String rdfXml = GenericRdfSerializer.serializeToRdfXml(object, ObjectClass.class);

// 从文件读取任意OSLC对象
ServiceProvider sp = GenericRdfSerializer.readFromFile("file.rdf", ServiceProvider.class);
Requirement req = GenericRdfSerializer.readFromFile("file.rdf", Requirement.class);

// 自动检测对象类型
Object obj = GenericRdfSerializer.autoDetectAndRead("file.rdf");
```

### 运行泛型演示

```bash
# Windows
.\run-generic-demo.bat

# 手动运行
mvn clean compile dependency:copy-dependencies
java -cp "target/classes;target/dependency/*" org.eclipse.lyo.example.GenericRdfDemo
```
