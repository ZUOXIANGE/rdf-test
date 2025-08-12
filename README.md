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

- `SimpleServiceProviderSerializer.java` - RDF 序列化和反序列化核心类
- `RdfFileReaderDemo.java` - RDF 文件读取演示程序
- `sample-*.rdf` - 示例 RDF 文件（ServiceProvider、Requirement、TestCase）
