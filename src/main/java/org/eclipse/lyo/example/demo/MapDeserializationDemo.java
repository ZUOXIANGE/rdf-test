package org.eclipse.lyo.example.demo;

import java.net.URI;
import java.util.Date;
import java.util.Map;

import org.eclipse.lyo.example.serializer.GenericRdfSerializer;
import org.eclipse.lyo.oslc4j.core.model.ServiceProvider;
import org.eclipse.lyo.oslc.domains.rm.Requirement;
import org.eclipse.lyo.oslc.domains.qm.TestCase;

/**
 * 演示RDF反序列化为Map<String, Object>的功能
 * 展示如何将RDF数据转换为通用的Map结构
 */
public class MapDeserializationDemo {

    public static void main(String[] args) {
        try {
            System.out.println("=== RDF反序列化为Map演示 ===\n");

            // 演示1：ServiceProvider反序列化为Map
            demonstrateServiceProviderToMap();

            // 演示2：Requirement反序列化为Map
            demonstrateRequirementToMap();

            // 演示3：TestCase反序列化为Map
            demonstrateTestCaseToMap();

            // 演示4：从现有RDF文件读取为Map
            demonstrateReadExistingFilesAsMap();

        } catch (Exception e) {
            System.err.println("演示失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 演示ServiceProvider序列化后反序列化为Map
     */
    private static void demonstrateServiceProviderToMap() throws Exception {
        System.out.println("1. ServiceProvider -> Map 演示");
        System.out.println("==============================");

        // 创建ServiceProvider对象
        ServiceProvider provider = new ServiceProvider();
        provider.setTitle("Map演示服务提供者");
        provider.setDescription("用于演示反序列化为Map的服务提供者");
        provider.setAbout(new URI("http://example.com/map-demo-provider"));

        // 序列化为RDF/XML
        String rdfXml = GenericRdfSerializer.serializeToRdfXml(provider, ServiceProvider.class);
        System.out.println("原始RDF/XML (前200字符):");
        System.out.println(rdfXml.substring(0, Math.min(200, rdfXml.length())) + "...");

        // 反序列化为Map
        Map<String, Object> mapResult = GenericRdfSerializer.deserializeToMap(rdfXml);
        if (mapResult != null) {
            System.out.println("\n反序列化为Map结果:");
            printMap(mapResult, 0);
        }

        System.out.println();
    }

    /**
     * 演示Requirement序列化后反序列化为Map
     */
    private static void demonstrateRequirementToMap() throws Exception {
        System.out.println("2. Requirement -> Map 演示");
        System.out.println("===========================");

        // 创建Requirement对象
        Requirement requirement = new Requirement();
        requirement.setTitle("Map演示需求");
        requirement.setDescription("用于演示反序列化为Map的需求");
        requirement.setAbout(new URI("http://example.com/requirements/map-demo"));
        requirement.setIdentifier("REQ-MAP-001");
        requirement.setCreated(new Date());

        // 序列化为RDF/XML
        String rdfXml = GenericRdfSerializer.serializeToRdfXml(requirement, Requirement.class);

        // 反序列化为Map
        Map<String, Object> mapResult = GenericRdfSerializer.deserializeToMap(rdfXml);
        if (mapResult != null) {
            System.out.println("反序列化为Map结果:");
            printMap(mapResult, 0);
        }

        System.out.println();
    }

    /**
     * 演示TestCase序列化后反序列化为Map
     */
    private static void demonstrateTestCaseToMap() throws Exception {
        System.out.println("3. TestCase -> Map 演示");
        System.out.println("========================");

        // 创建TestCase对象
        TestCase testCase = new TestCase();
        testCase.setTitle("Map演示测试用例");
        testCase.setDescription("用于演示反序列化为Map的测试用例");
        testCase.setAbout(new URI("http://example.com/testcases/map-demo"));
        testCase.setIdentifier("TC-MAP-001");
        testCase.setCreated(new Date());

        // 序列化为RDF/XML
        String rdfXml = GenericRdfSerializer.serializeToRdfXml(testCase, TestCase.class);

        // 反序列化为Map
        Map<String, Object> mapResult = GenericRdfSerializer.deserializeToMap(rdfXml);
        if (mapResult != null) {
            System.out.println("反序列化为Map结果:");
            printMap(mapResult, 0);
        }

        System.out.println();
    }

    /**
     * 演示从现有RDF文件读取为Map
     */
    private static void demonstrateReadExistingFilesAsMap() {
        System.out.println("4. 从现有RDF文件读取为Map演示");
        System.out.println("==============================");

        // 尝试读取现有的示例文件
//        String[] testFiles = {
//            "examples/sample-serviceprovider.rdf",
//            "examples/sample-requirement.rdf",
//            "examples/sample-testcase.rdf",
//            "generic-demo-serviceprovider.rdf",
//            "generic-demo-requirement.rdf",
//            "generic-demo-testcase.rdf"
//        };

        var testFiles = new String[]{
                "examples/req.rdf"
        };

        for (String filePath : testFiles) {
            System.out.println("\n尝试读取文件: " + filePath);
            Map<String, Object> mapResult = GenericRdfSerializer.readFromFileAsMap(filePath);
            if (mapResult != null && !mapResult.isEmpty()) {
                System.out.println("文件内容 (Map格式):");
                printMap(mapResult, 0);
                System.out.println("--- 文件读取完成 ---");
            } else {
                System.out.println("文件不存在或读取失败");
            }
        }
    }

    /**
     * 递归打印Map内容，支持嵌套结构
     *
     * @param map    要打印的Map
     * @param indent 缩进级别
     */
    @SuppressWarnings("unchecked")
    private static void printMap(Map<String, Object> map, int indent) {
        String indentStr = "  ".repeat(indent);

        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            if (value instanceof Map) {
                System.out.println(indentStr + key + " -> {");
                printMap((Map<String, Object>) value, indent + 1);
                System.out.println(indentStr + "}");
            } else {
                // 截断过长的值以便于阅读
                String valueStr = value.toString();
                if (valueStr.length() > 100) {
                    valueStr = valueStr.substring(0, 100) + "...";
                }
                System.out.println(indentStr + key + " -> " + valueStr);
            }
        }
    }
}