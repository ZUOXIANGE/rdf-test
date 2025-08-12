package org.eclipse.lyo.example;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

// Domain objects
import org.eclipse.lyo.oslc.domains.rm.Requirement;
import org.eclipse.lyo.oslc.domains.qm.TestCase;

import org.eclipse.lyo.oslc4j.core.model.CreationFactory;
import org.eclipse.lyo.oslc4j.core.model.Dialog;
import org.eclipse.lyo.oslc4j.core.model.Publisher;
import org.eclipse.lyo.oslc4j.core.model.QueryCapability;
import org.eclipse.lyo.oslc4j.core.model.Service;
import org.eclipse.lyo.oslc4j.core.model.ServiceProvider;
import org.eclipse.lyo.oslc4j.provider.jena.OslcRdfXmlProvider;

/**
 * 简化的控制台程序，专门演示如何使用 AbstractOslcRdfXmlProvider 的实现类
 * OslcRdfXmlProvider 将 ServiceProvider 对象序列化为 RDF 文档
 */
public class SimpleServiceProviderSerializer {

    public static void main(String[] args) {
        try {
            System.out.println("开始创建 ServiceProvider 对象...");

            // 1. 创建 ServiceProvider 对象
            ServiceProvider serviceProvider = createServiceProvider();

            System.out.println("ServiceProvider 对象创建成功！");
            System.out.println("标题: " + serviceProvider.getTitle());
            System.out.println("描述: " + serviceProvider.getDescription());
            System.out.println("服务数量: " + serviceProvider.getServices().length);

            System.out.println("\n=== 开始序列化 ===");

            // 2. 使用 AbstractOslcRdfXmlProvider 的实现类进行序列化
            String rdfXml = serializeToRdfXml(serviceProvider);

            // 3. 输出结果
            System.out.println("ServiceProvider 序列化为 RDF/XML:");
            System.out.println("=====================================");
            System.out.println(rdfXml);

            System.out.println("\n=== 序列化完成 ===");

            // 4. 演示保存到文件和从文件读取
            System.out.println("\n=== 演示文件操作 ===");
            String fileName = "sample-serviceprovider.rdf";

            // 保存到文件
            saveRdfToFile(rdfXml, fileName);
            System.out.println("RDF内容已保存到文件: " + fileName);

            // 从文件读取并反序列化
            System.out.println("\n从文件读取并反序列化ServiceProvider对象...");

            var readFile = "serviceprovider1.rdf";
            ServiceProvider deserializedProvider = deserializeFromRdfFile(readFile);

            if (deserializedProvider != null) {
                System.out.println("反序列化成功！");
                System.out.println("读取的标题: " + deserializedProvider.getTitle());
                System.out.println("读取的描述: " + deserializedProvider.getDescription());
                System.out.println("读取的服务数量: " + deserializedProvider.getServices().length);
            }

        } catch (Exception e) {
            System.err.println("操作失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 创建一个功能完整的 ServiceProvider 对象
     */
    private static ServiceProvider createServiceProvider() throws URISyntaxException {
        // 创建发布者
        Publisher publisher = new Publisher("Eclipse Lyo 示例公司", "urn:eclipse:lyo:example:publisher:2024");
        publisher.setLabel("Lyo示例");
        publisher.setIcon(new URI("http://example.com/icons/favicon.ico"));

        // 创建服务提供者
        ServiceProvider serviceProvider = new ServiceProvider();
        serviceProvider.setTitle("Eclipse Lyo 示例服务提供者");
        serviceProvider.setDescription("这是一个功能完整的OSLC服务提供者示例，展示了各种OSLC能力");
        serviceProvider.setAbout(new URI("http://example.com/serviceprovider"));
        serviceProvider.setIdentifier("urn:eclipse:lyo:example:serviceprovider:2024");
        serviceProvider.setDetails(new URI[]{new URI("http://example.com/serviceprovider/details")});
        serviceProvider.setPublisher(publisher);

        // 创建需求管理服务
        Service requirementsService = createRequirementsService();
        serviceProvider.addService(requirementsService);

        // 创建变更管理服务
        Service changeManagementService = createChangeManagementService();
        serviceProvider.addService(changeManagementService);

        // 创建测试管理服务
        Service testManagementService = createTestManagementService();
        serviceProvider.addService(testManagementService);

        return serviceProvider;
    }

    private static Service createRequirementsService() throws URISyntaxException {
        Service service = new Service(new URI("http://open-services.net/ns/rm#"));

        // 添加查询能力
        QueryCapability queryCapability = new QueryCapability(
                "需求查询能力",
                new URI("http://example.com/requirements/query")
        );
        queryCapability.setLabel("查询需求");
        queryCapability.addResourceType(new URI("http://open-services.net/ns/rm#Requirement"));
        queryCapability.addUsage(new URI("http://open-services.net/ns/core#default"));
        queryCapability.setResourceShape(new URI("http://example.com/shapes/requirement"));
        service.addQueryCapability(queryCapability);

        // 添加创建工厂
        CreationFactory creationFactory = new CreationFactory(
                "需求创建工厂",
                new URI("http://example.com/requirements/create")
        );
        creationFactory.setLabel("创建需求");
        creationFactory.addResourceType(new URI("http://open-services.net/ns/rm#Requirement"));
        creationFactory.addUsage(new URI("http://open-services.net/ns/core#default"));
        creationFactory.addResourceShape(new URI("http://example.com/shapes/requirement"));
        service.addCreationFactory(creationFactory);

        // 添加选择对话框
        Dialog selectionDialog = new Dialog(
                "需求选择对话框",
                new URI("http://example.com/requirements/selector")
        );
        selectionDialog.setLabel("选择需求");
        selectionDialog.setHintWidth("600px");
        selectionDialog.setHintHeight("400px");
        selectionDialog.addResourceType(new URI("http://open-services.net/ns/rm#Requirement"));
        selectionDialog.addUsage(new URI("http://open-services.net/ns/core#default"));
        service.addSelectionDialog(selectionDialog);

        // 添加创建对话框
        Dialog creationDialog = new Dialog(
                "需求创建对话框",
                new URI("http://example.com/requirements/creator")
        );
        creationDialog.setLabel("创建需求");
        creationDialog.setHintWidth("800px");
        creationDialog.setHintHeight("600px");
        creationDialog.addResourceType(new URI("http://open-services.net/ns/rm#Requirement"));
        creationDialog.addUsage(new URI("http://open-services.net/ns/core#default"));
        service.addCreationDialog(creationDialog);

        return service;
    }

    private static Service createChangeManagementService() throws URISyntaxException {
        Service service = new Service(new URI("http://open-services.net/ns/cm#"));

        // 添加查询能力
        QueryCapability queryCapability = new QueryCapability(
                "变更请求查询能力",
                new URI("http://example.com/changeRequests/query")
        );
        queryCapability.setLabel("查询变更请求");
        queryCapability.addResourceType(new URI("http://open-services.net/ns/cm#ChangeRequest"));
        queryCapability.addUsage(new URI("http://open-services.net/ns/core#default"));
        queryCapability.setResourceShape(new URI("http://example.com/shapes/changerequest"));
        service.addQueryCapability(queryCapability);

        // 添加创建工厂
        CreationFactory creationFactory = new CreationFactory(
                "变更请求创建工厂",
                new URI("http://example.com/changeRequests/create")
        );
        creationFactory.setLabel("创建变更请求");
        creationFactory.addResourceType(new URI("http://open-services.net/ns/cm#ChangeRequest"));
        creationFactory.addUsage(new URI("http://open-services.net/ns/core#default"));
        creationFactory.addResourceShape(new URI("http://example.com/shapes/changerequest"));
        service.addCreationFactory(creationFactory);

        // 添加选择对话框
        Dialog selectionDialog = new Dialog(
                "变更请求选择对话框",
                new URI("http://example.com/changeRequests/selector")
        );
        selectionDialog.setLabel("选择变更请求");
        selectionDialog.setHintWidth("700px");
        selectionDialog.setHintHeight("500px");
        selectionDialog.addResourceType(new URI("http://open-services.net/ns/cm#ChangeRequest"));
        selectionDialog.addUsage(new URI("http://open-services.net/ns/core#default"));
        service.addSelectionDialog(selectionDialog);

        return service;
    }

    private static Service createTestManagementService() throws URISyntaxException {
        Service service = new Service(new URI("http://open-services.net/ns/qm#"));

        // 添加测试计划查询能力
        QueryCapability testPlanQuery = new QueryCapability(
                "测试计划查询能力",
                new URI("http://example.com/testPlans/query")
        );
        testPlanQuery.setLabel("查询测试计划");
        testPlanQuery.addResourceType(new URI("http://open-services.net/ns/qm#TestPlan"));
        testPlanQuery.addUsage(new URI("http://open-services.net/ns/core#default"));
        service.addQueryCapability(testPlanQuery);

        // 添加测试用例查询能力
        QueryCapability testCaseQuery = new QueryCapability(
                "测试用例查询能力",
                new URI("http://example.com/testCases/query")
        );
        testCaseQuery.setLabel("查询测试用例");
        testCaseQuery.addResourceType(new URI("http://open-services.net/ns/qm#TestCase"));
        testCaseQuery.addUsage(new URI("http://open-services.net/ns/core#default"));
        service.addQueryCapability(testCaseQuery);

        // 添加测试执行记录查询能力
        QueryCapability testResultQuery = new QueryCapability(
                "测试执行记录查询能力",
                new URI("http://example.com/testResults/query")
        );
        testResultQuery.setLabel("查询测试执行记录");
        testResultQuery.addResourceType(new URI("http://open-services.net/ns/qm#TestResult"));
        testResultQuery.addUsage(new URI("http://open-services.net/ns/core#default"));
        service.addQueryCapability(testResultQuery);

        // 添加测试用例创建工厂
        CreationFactory testCaseFactory = new CreationFactory(
                "测试用例创建工厂",
                new URI("http://example.com/testCases/create")
        );
        testCaseFactory.setLabel("创建测试用例");
        testCaseFactory.addResourceType(new URI("http://open-services.net/ns/qm#TestCase"));
        testCaseFactory.addUsage(new URI("http://open-services.net/ns/core#default"));
        testCaseFactory.addResourceShape(new URI("http://example.com/shapes/testcase"));
        service.addCreationFactory(testCaseFactory);

        // 添加测试执行记录创建工厂
        CreationFactory testResultFactory = new CreationFactory(
                "测试执行记录创建工厂",
                new URI("http://example.com/testResults/create")
        );
        testResultFactory.setLabel("创建测试执行记录");
        testResultFactory.addResourceType(new URI("http://open-services.net/ns/qm#TestResult"));
        testResultFactory.addUsage(new URI("http://open-services.net/ns/core#default"));
        testResultFactory.addResourceShape(new URI("http://example.com/shapes/testresult"));
        service.addCreationFactory(testResultFactory);

        return service;
    }

    /**
     * 使用 AbstractOslcRdfXmlProvider 的实现类 OslcRdfXmlProvider 进行序列化
     */
    private static String serializeToRdfXml(ServiceProvider serviceProvider) throws IOException {
        // 创建 OslcRdfXmlProvider 实例（AbstractOslcRdfXmlProvider 的实现）
        OslcRdfXmlProvider provider = new OslcRdfXmlProvider();

        // 创建输出流
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            // 调用 AbstractOslcRdfXmlProvider 的 writeTo 方法进行序列化
            provider.writeTo(
                    serviceProvider,                                    // 要序列化的对象
                    ServiceProvider.class,                              // 对象类型
                    ServiceProvider.class,                              // 泛型类型
                    null,                                               // 注解
                    jakarta.ws.rs.core.MediaType.APPLICATION_XML_TYPE, // 媒体类型
                    null,                                               // HTTP 头
                    outputStream                                        // 输出流
            );

            return outputStream.toString("UTF-8");

        } finally {
            outputStream.close();
        }
    }

    /**
     * 将RDF内容保存到文件
     */
    private static void saveRdfToFile(String rdfContent, String fileName) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write(rdfContent.getBytes("UTF-8"));
        }
    }

    /**
     * 从RDF文件读取并反序列化为ServiceProvider对象
     */
    public static ServiceProvider deserializeFromRdfFile(String fileName) throws IOException {
        try {
            // 读取文件内容
            byte[] fileContent = Files.readAllBytes(Paths.get(fileName));

            // 使用OslcRdfXmlProvider进行反序列化
            return deserializeFromRdfXml(new ByteArrayInputStream(fileContent));

        } catch (Exception e) {
            System.err.println("从文件反序列化失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF/XML输入流反序列化为ServiceProvider对象
     */
    public static ServiceProvider deserializeFromRdfXml(InputStream inputStream) throws IOException {
        try {
            // 将inputStream内容读取为字符串并打印
            String content = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            System.out.println("输入流内容:");
            System.out.println("===========================");
            System.out.println(content);
            System.out.println("===========================");
            
            // 使用读取的内容创建新的ByteArrayInputStream
            InputStream newInputStream = new ByteArrayInputStream(content.getBytes("UTF-8"));

            // 创建OslcRdfXmlProvider实例
            OslcRdfXmlProvider provider = new OslcRdfXmlProvider();

            // 使用provider的readFrom方法进行反序列化
            @SuppressWarnings("unchecked")
            ServiceProvider serviceProvider = (ServiceProvider) provider.readFrom(
                    (Class<Object>) (Class<?>) ServiceProvider.class,   // 目标类型
                    ServiceProvider.class,                              // 泛型类型
                    null,                                               // 注解
                    jakarta.ws.rs.core.MediaType.APPLICATION_XML_TYPE, // 媒体类型
                    null,                                               // HTTP头
                    newInputStream                                      // 输入流
            );

            return serviceProvider;

        } catch (Exception e) {
            System.err.println("RDF反序列化失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF文件路径读取并反序列化为ServiceProvider对象（重载方法）
     */
    public static ServiceProvider readServiceProviderFromFile(String filePath) {
        try {
            System.out.println("正在从文件读取ServiceProvider: " + filePath);

            // 检查文件是否存在
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("文件不存在: " + filePath);
                return null;
            }

            // 使用FileInputStream读取文件
            try (FileInputStream fis = new FileInputStream(file)) {
                ServiceProvider provider = deserializeFromRdfXml(fis);

                if (provider != null) {
                    System.out.println("成功从文件读取ServiceProvider对象");
                } else {
                    System.err.println("反序列化返回null对象");
                }

                return provider;
            }

        } catch (Exception e) {
            System.err.println("读取文件失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF/XML输入流反序列化为Requirement对象
     */
    public static Requirement deserializeRequirementFromRdfXml(InputStream inputStream) throws IOException {
        try {
            // 创建OslcRdfXmlProvider实例
            OslcRdfXmlProvider provider = new OslcRdfXmlProvider();

            // 使用provider的readFrom方法进行反序列化
            @SuppressWarnings("unchecked")
            Requirement requirement = (Requirement) provider.readFrom(
                    (Class<Object>) (Class<?>) Requirement.class,       // 目标类型
                    Requirement.class,                                  // 泛型类型
                    null,                                               // 注解
                    jakarta.ws.rs.core.MediaType.APPLICATION_XML_TYPE, // 媒体类型
                    null,                                               // HTTP头
                    inputStream                                         // 输入流
            );

            return requirement;

        } catch (Exception e) {
            System.err.println("Requirement RDF反序列化失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF文件读取并反序列化为Requirement对象
     */
    public static Requirement readRequirementFromFile(String filePath) {
        try {
            System.out.println("正在从文件读取Requirement: " + filePath);

            // 检查文件是否存在
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("文件不存在: " + filePath);
                return null;
            }

            // 使用FileInputStream读取文件
            try (FileInputStream fis = new FileInputStream(file)) {
                Requirement requirement = deserializeRequirementFromRdfXml(fis);

                if (requirement != null) {
                    System.out.println("成功从文件读取Requirement对象");
                } else {
                    System.err.println("Requirement反序列化返回null对象");
                }

                return requirement;
            }

        } catch (Exception e) {
            System.err.println("读取Requirement文件失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF/XML输入流反序列化为TestCase对象
     */
    public static TestCase deserializeTestCaseFromRdfXml(InputStream inputStream) throws IOException {
        try {
            // 创建OslcRdfXmlProvider实例
            OslcRdfXmlProvider provider = new OslcRdfXmlProvider();

            // 使用provider的readFrom方法进行反序列化
            @SuppressWarnings("unchecked")
            TestCase testCase = (TestCase) provider.readFrom(
                    (Class<Object>) (Class<?>) TestCase.class,          // 目标类型
                    TestCase.class,                                     // 泛型类型
                    null,                                               // 注解
                    jakarta.ws.rs.core.MediaType.APPLICATION_XML_TYPE, // 媒体类型
                    null,                                               // HTTP头
                    inputStream                                         // 输入流
            );

            return testCase;

        } catch (Exception e) {
            System.err.println("TestCase RDF反序列化失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF文件读取并反序列化为TestCase对象
     */
    public static TestCase readTestCaseFromFile(String filePath) {
        try {
            System.out.println("正在从文件读取TestCase: " + filePath);

            // 检查文件是否存在
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("文件不存在: " + filePath);
                return null;
            }

            // 使用FileInputStream读取文件
            try (FileInputStream fis = new FileInputStream(file)) {
                TestCase testCase = deserializeTestCaseFromRdfXml(fis);

                if (testCase != null) {
                    System.out.println("成功从文件读取TestCase对象");
                } else {
                    System.err.println("TestCase反序列化返回null对象");
                }

                return testCase;
            }

        } catch (Exception e) {
            System.err.println("读取TestCase文件失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}