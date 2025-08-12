# Eclipse Lyo RDF 序列化示例

这是一个演示如何使用 Eclipse Lyo OSLC4J 库将 ServiceProvider 对象序列化为 RDF 文档的示例项目。

## 项目描述

本项目展示了如何使用 `AbstractOslcRdfXmlProvider` 的实现类 `OslcRdfXmlProvider` 来序列化 OSLC ServiceProvider 对象。项目创建了一个功能完整的 ServiceProvider，包含多个服务（需求管理、变更管理、测试管理），并将其序列化为 RDF/XML 格式。

## 主要功能

- **ServiceProvider对象创建**：演示如何创建包含多种服务的ServiceProvider对象
- **RDF/XML序列化**：使用Eclipse Lyo的OslcRdfXmlProvider将对象序列化为RDF/XML格式
- **RDF文件读取与反序列化**：从RDF/XML文件读取并反序列化为ServiceProvider对象
- **文件操作演示**：保存RDF内容到文件并从文件读取
- **多种OSLC服务支持**：包括需求管理、变更管理和测试管理服务
- **完整的服务配置**：展示查询能力、创建工厂和对话框的配置

## 技术栈

- **Java 11+**
- **Eclipse Lyo OSLC4J** - OSLC 标准实现
- **Apache Jena** - RDF 处理
- **Maven** - 项目管理和构建

## 项目结构

```
rdf-test/
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── eclipse/
│                   └── lyo/
│                       └── example/
│                           └── SimpleServiceProviderSerializer.java
├── pom.xml
├── run-simple-serializer.bat    # Windows 运行脚本
├── run-simple-serializer.sh     # Linux/Mac 运行脚本
└── README.md
```

## 快速开始

### 前提条件

- Java 11 或更高版本
- Maven 3.6 或更高版本

### 运行方式

#### 方式一：使用运行脚本（推荐）

**Windows:**
```bash
# 运行序列化演示
run-simple-serializer.bat

# 运行RDF文件读取演示
run-reader-demo.bat
```

**Linux/Mac:**
```bash
chmod +x run-simple-serializer.sh
./run-simple-serializer.sh
```

#### 方式二：使用 Maven 命令

```bash
# 编译项目
mvn clean compile

# 下载依赖
mvn dependency:copy-dependencies

# 运行程序
mvn exec:java
```

#### 方式三：手动运行

```bash
# 编译
mvn clean compile

# 下载依赖到 target/dependency
mvn dependency:copy-dependencies

# 运行序列化演示（Windows）
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.SimpleServiceProviderSerializer

# 运行序列化演示（Linux/Mac）
java -cp "target/classes:target/dependency/*" org.eclipse.lyo.example.SimpleServiceProviderSerializer

# 运行RDF文件读取演示（Windows）
java -cp "target\classes;target\dependency\*" org.eclipse.lyo.example.RdfFileReaderDemo [文件名]

# 运行RDF文件读取演示（Linux/Mac）
java -cp "target/classes:target/dependency/*" org.eclipse.lyo.example.RdfFileReaderDemo [文件名]
```

## 输出示例

### 序列化演示输出

程序运行后会输出类似以下的RDF/XML内容：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<rdf:RDF xmlns:rdf="http://www.w3.org/1999/02/22-rdf-syntax-ns#"
         xmlns:oslc="http://open-services.net/ns/core#"
         xmlns:dcterms="http://purl.org/dc/terms/">
  <oslc:ServiceProvider rdf:about="http://example.com/serviceprovider">
    <dcterms:title>Eclipse Lyo 示例服务提供者</dcterms:title>
    <dcterms:description>这是一个功能完整的OSLC服务提供者示例</dcterms:description>
    <!-- 更多RDF内容... -->
  </oslc:ServiceProvider>
</rdf:RDF>
```

### RDF文件读取演示输出

```
=== RDF文件读取演示 ===
正在读取RDF文件: sample-serviceprovider.rdf
正在从文件读取ServiceProvider: sample-serviceprovider.rdf
成功从文件读取ServiceProvider对象

=== ServiceProvider 信息 ===
标题: Eclipse Lyo 示例服务提供者
描述: 这是一个功能完整的OSLC服务提供者示例，展示了各种OSLC能力
标识符: urn:eclipse:lyo:example:serviceprovider:2024
关于URI: http://example.com/serviceprovider

发布者信息:
  名称: Eclipse Lyo 示例公司
  标识符: urn:eclipse:lyo:example:publisher:2024
  标签: Lyo示例
  图标: http://example.com/icons/favicon.ico

服务列表 (共 3 个):

服务 1:
  域: http://open-services.net/ns/rm#
  查询能力数量: 1
  创建工厂数量: 1
  选择对话框数量: 1
  创建对话框数量: 1

服务 2:
  域: http://open-services.net/ns/cm#
  查询能力数量: 1
  创建工厂数量: 1
  选择对话框数量: 1
  创建对话框数量: 0

服务 3:
  域: http://open-services.net/ns/qm#
  查询能力数量: 3
  创建工厂数量: 2
  选择对话框数量: 0
  创建对话框数量: 0

=== 读取完成 ===
```

## 代码说明

### 主要类

- `SimpleServiceProviderSerializer` - 主程序类，演示序列化过程

### 核心功能

1. **ServiceProvider 创建** - 创建包含发布者信息和多个服务的 ServiceProvider
2. **服务配置** - 配置需求管理、变更管理和测试管理服务
3. **RDF 序列化** - 使用 OslcRdfXmlProvider 进行序列化
4. **XML 格式化** - 美化输出的 XML 文档

## 依赖说明

项目主要依赖：
- `lyo-core-model` - Eclipse Lyo 核心模型
- `oslc4j-core` - OSLC4J 核心库
- `oslc4j-jena-provider` - Jena RDF 提供者
- `jakarta.ws.rs-api` - JAX-RS API
- `slf4j` - 日志框架
