package org.eclipse.lyo.example.demo;

import java.net.URI;
import java.util.Date;

import org.eclipse.lyo.oslc4j.core.model.ServiceProvider;
import org.eclipse.lyo.oslc.domains.rm.Requirement;
import org.eclipse.lyo.oslc.domains.qm.TestCase;
import org.eclipse.lyo.oslc4j.core.model.Link;
import org.eclipse.lyo.example.serializer.GenericRdfSerializer;

/**
 * 演示泛型RDF序列化工具类的使用
 * 展示如何用更简洁的代码处理多种OSLC对象类型
 */
public class GenericRdfDemo {

    public static void main(String[] args) {
        try {
            System.out.println("=== 泛型RDF序列化演示 ===\n");

            // 演示1：ServiceProvider序列化和反序列化
            demonstrateServiceProvider();

            // 演示2：Requirement序列化和反序列化
            demonstrateRequirement();

            // 演示3：TestCase序列化和反序列化
            demonstrateTestCase();

            // 演示4：自动检测功能
            demonstrateAutoDetection();

        } catch (Exception e) {
            System.err.println("演示失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 演示ServiceProvider的序列化和反序列化
     */
    private static void demonstrateServiceProvider() throws Exception {
        System.out.println("1. ServiceProvider 演示");
        System.out.println("========================");

        // 创建ServiceProvider对象（简化版）
        ServiceProvider provider = new ServiceProvider();
        provider.setTitle("泛型演示服务提供者");
        provider.setDescription("使用泛型工具类创建的服务提供者");
        provider.setAbout(new URI("http://example.com/generic-demo"));

        // 序列化
        String rdfXml = GenericRdfSerializer.serializeToRdfXml(provider, ServiceProvider.class);
        System.out.println("序列化结果:");
        System.out.println(rdfXml.substring(0, Math.min(200, rdfXml.length())) + "...");

        // 保存到文件
        String fileName = "generic-demo-serviceprovider.rdf";
        GenericRdfSerializer.serializeAndSaveToFile(provider, ServiceProvider.class, fileName);

        // 从文件读取
        ServiceProvider readProvider = GenericRdfSerializer.readFromFile(fileName, ServiceProvider.class);
        if (readProvider != null) {
            System.out.println("读取成功 - 标题: " + readProvider.getTitle());
        }

        System.out.println();
    }

    /**
     * 演示Requirement的序列化和反序列化
     */
    private static void demonstrateRequirement() throws Exception {
        System.out.println("2. Requirement 演示");
        System.out.println("===================");

        // 创建Requirement对象
        Requirement requirement = new Requirement();
        requirement.setTitle("泛型演示需求");
        requirement.setDescription("使用泛型工具类创建的需求");
        requirement.setAbout(new URI("http://example.com/requirements/generic-demo"));
        requirement.setIdentifier("REQ-GENERIC-001");
        requirement.setCreated(new Date());

        // 序列化并保存
        String fileName = "generic-demo-requirement.rdf";
        GenericRdfSerializer.serializeAndSaveToFile(requirement, Requirement.class, fileName);

        // 从文件读取
        Requirement readRequirement = GenericRdfSerializer.readFromFile(fileName, Requirement.class);
        if (readRequirement != null) {
            System.out.println("读取成功 - 标题: " + readRequirement.getTitle());
            System.out.println("标识符: " + readRequirement.getIdentifier());
        }

        System.out.println();
    }

    /**
     * 演示TestCase的序列化和反序列化
     */
    private static void demonstrateTestCase() throws Exception {
        System.out.println("3. TestCase 演示");
        System.out.println("================");

        // 创建TestCase对象
        TestCase testCase = new TestCase();
        testCase.setTitle("泛型演示测试用例");
        testCase.setDescription("使用泛型工具类创建的测试用例");
        testCase.setAbout(new URI("http://example.com/testcases/generic-demo"));
        testCase.setIdentifier("TC-GENERIC-001");
        testCase.setCreated(new Date());

        // 序列化并保存
        String fileName = "generic-demo-testcase.rdf";
        GenericRdfSerializer.serializeAndSaveToFile(testCase, TestCase.class, fileName);

        // 从文件读取
        TestCase readTestCase = GenericRdfSerializer.readFromFile(fileName, TestCase.class);
        if (readTestCase != null) {
            System.out.println("读取成功 - 标题: " + readTestCase.getTitle());
            System.out.println("标识符: " + readTestCase.getIdentifier());
        }

        System.out.println();
    }

    /**
     * 演示自动检测功能
     */
    private static void demonstrateAutoDetection() {
        System.out.println("4. 自动检测演示");
        System.out.println("===============");

        String[] testFiles = {
            "generic-demo-serviceprovider.rdf",
            "generic-demo-requirement.rdf", 
            "generic-demo-testcase.rdf"
        };

        for (String fileName : testFiles) {
            System.out.println("检测文件: " + fileName);
            Object result = GenericRdfSerializer.autoDetectAndRead(fileName);
            if (result != null) {
                System.out.println("检测到类型: " + result.getClass().getSimpleName());
                
                // 根据类型显示基本信息
                if (result instanceof ServiceProvider) {
                    ServiceProvider sp = (ServiceProvider) result;
                    System.out.println("  标题: " + sp.getTitle());
                } else if (result instanceof Requirement) {
                    Requirement req = (Requirement) result;
                    System.out.println("  标题: " + req.getTitle());
                    System.out.println("  标识符: " + req.getIdentifier());
                } else if (result instanceof TestCase) {
                    TestCase tc = (TestCase) result;
                    System.out.println("  标题: " + tc.getTitle());
                    System.out.println("  标识符: " + tc.getIdentifier());
                }
            }
            System.out.println();
        }
    }
}