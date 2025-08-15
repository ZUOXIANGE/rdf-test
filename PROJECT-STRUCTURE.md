# 项目结构说明

## 目录结构

```
rdf-test/
├── examples/                    # 示例RDF文件
│   ├── sample-serviceprovider.rdf
│   ├── sample-requirement.rdf
│   ├── sample-testcase.rdf
│   └── generic-demo-*.rdf      # 泛型演示生成的文件
├── scripts/                     # 运行脚本
│   ├── run-simple-serializer.bat/.sh
│   ├── run-generic-demo.bat
│   ├── run-reader-demo.bat
│   └── run-multi-type-demo.bat
├── src/main/java/org/eclipse/lyo/example/
│   ├── serializer/             # 序列化工具类
│   │   ├── GenericRdfSerializer.java      # 泛型序列化工具（推荐）
│   │   └── SimpleServiceProviderSerializer.java  # 传统序列化工具
│   └── demo/                   # 演示程序
│       ├── GenericRdfDemo.java            # 泛型工具演示
│       └── RdfFileReaderDemo.java         # 文件读取演示
├── src/main/resources/         # 资源文件目录
├── target/                     # Maven构建输出
├── quick-start.bat            # 快速启动菜单
├── pom.xml                    # Maven配置
└── README.md                  # 项目说明
```

## 包结构说明

### org.eclipse.lyo.example.serializer
- **GenericRdfSerializer**: 泛型RDF序列化工具类，支持多种OSLC对象类型
  - 支持反序列化为Map<String, Object>（新功能）
  - 提供deserializeToMap()和readFromFileAsMap()方法
- **SimpleServiceProviderSerializer**: 传统序列化工具类，保持向后兼容

### org.eclipse.lyo.example.demo  
- **GenericRdfDemo**: 展示泛型工具类的使用方法
- **MapDeserializationDemo**: 演示RDF反序列化为Map的功能（新增）
- **RdfFileReaderDemo**: 命令行RDF文件读取演示

## 快速开始

1. **使用快速启动菜单**:
   ```bash
   .\quick-start.bat
   ```

2. **直接运行特定演示**:
   ```bash
   # 泛型演示（推荐）
   .\scripts\run-generic-demo.bat
   
   # 多类型文件读取演示
   .\scripts\run-multi-type-demo.bat
   
   # Map反序列化演示（新功能）
   .\scripts\run-map-demo.bat
   ```

## 设计优势

1. **清晰的包结构**: 将序列化工具和演示程序分离
2. **文件组织**: 示例文件和脚本分别存放在专门目录
3. **泛型优化**: 使用泛型减少代码重复，提高可维护性
4. **灵活的数据格式**: 支持反序列化为强类型对象或通用Map结构
5. **向后兼容**: 保留原有API，标记为deprecated
6. **便捷启动**: 提供快速启动菜单和多种运行方式