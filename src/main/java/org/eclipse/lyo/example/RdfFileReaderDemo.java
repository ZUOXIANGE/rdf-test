package org.eclipse.lyo.example;

import org.eclipse.lyo.oslc4j.core.model.Service;
import org.eclipse.lyo.oslc4j.core.model.ServiceProvider;
import org.eclipse.lyo.oslc.domains.rm.Requirement;
import org.eclipse.lyo.oslc.domains.qm.TestCase;

/**
 * 演示如何从RDF文件读取ServiceProvider对象的独立程序
 */
public class RdfFileReaderDemo {

    public static void main(String[] args) {
        System.out.println("=== RDF文件读取演示 ===");
        
        // 检查命令行参数
        String fileName = "sample-serviceprovider.rdf";
        String objectType = "auto"; // 默认自动检测
        
        if (args.length > 0) {
            fileName = args[0];
        }
        if (args.length > 1) {
            objectType = args[1].toLowerCase();
        }
        
        System.out.println("正在读取RDF文件: " + fileName);
        System.out.println("对象类型: " + objectType);
        
        // 根据指定类型或自动检测来读取不同类型的对象
        if ("requirement".equals(objectType) || "req".equals(objectType)) {
            readAndDisplayRequirement(fileName);
        } else if ("testcase".equals(objectType) || "tc".equals(objectType)) {
            readAndDisplayTestCase(fileName);
        } else if ("serviceprovider".equals(objectType) || "sp".equals(objectType)) {
            readAndDisplayServiceProvider(fileName);
        } else {
            // 自动检测模式：尝试不同的类型
            autoDetectAndRead(fileName);
        }
    }
    
    /**
     * 显示ServiceProvider的详细信息
     */
    private static void displayServiceProviderInfo(ServiceProvider provider) {
        System.out.println("\n=== ServiceProvider 信息 ===");
        System.out.println("标题: " + provider.getTitle());
        System.out.println("描述: " + provider.getDescription());
        System.out.println("标识符: " + provider.getIdentifier());
        System.out.println("关于URI: " + provider.getAbout());
        
        if (provider.getPublisher() != null) {
            System.out.println("\n发布者信息:");
            System.out.println("  名称: " + provider.getPublisher().getTitle());
            System.out.println("  标识符: " + provider.getPublisher().getIdentifier());
            System.out.println("  标签: " + provider.getPublisher().getLabel());
            if (provider.getPublisher().getIcon() != null) {
                System.out.println("  图标: " + provider.getPublisher().getIcon());
            }
        }
        
        Service[] services = provider.getServices();
        System.out.println("\n服务列表 (共 " + services.length + " 个):");
        
        for (int i = 0; i < services.length; i++) {
            Service service = services[i];
            System.out.println("\n服务 " + (i + 1) + ":");
            System.out.println("  域: " + service.getDomain());
            
            if (service.getQueryCapabilities() != null) {
                System.out.println("  查询能力数量: " + service.getQueryCapabilities().length);
            }
            
            if (service.getCreationFactories() != null) {
                System.out.println("  创建工厂数量: " + service.getCreationFactories().length);
            }
            
            if (service.getSelectionDialogs() != null) {
                System.out.println("  选择对话框数量: " + service.getSelectionDialogs().length);
            }
            
            if (service.getCreationDialogs() != null) {
                System.out.println("  创建对话框数量: " + service.getCreationDialogs().length);
            }
        }
        
        System.out.println("\n=== 读取完成 ===");
    }

    /**
     * 自动检测RDF文件类型并读取
     */
    private static void autoDetectAndRead(String fileName) {
        System.out.println("\n=== 自动检测模式 ===");
        
        // 首先尝试读取为ServiceProvider
        System.out.println("尝试读取为ServiceProvider...");
        ServiceProvider serviceProvider = SimpleServiceProviderSerializer.readServiceProviderFromFile(fileName);
        if (serviceProvider != null) {
            displayServiceProviderInfo(serviceProvider);
            return;
        }
        
        // 然后尝试读取为Requirement
        System.out.println("尝试读取为Requirement...");
        Requirement requirement = SimpleServiceProviderSerializer.readRequirementFromFile(fileName);
        if (requirement != null) {
            displayRequirementInfo(requirement);
            return;
        }
        
        // 最后尝试读取为TestCase
        System.out.println("尝试读取为TestCase...");
        TestCase testCase = SimpleServiceProviderSerializer.readTestCaseFromFile(fileName);
        if (testCase != null) {
            displayTestCaseInfo(testCase);
            return;
        }
        
        System.err.println("无法识别RDF文件类型或读取失败");
    }

    /**
     * 读取并显示ServiceProvider对象
     */
    private static void readAndDisplayServiceProvider(String fileName) {
        ServiceProvider serviceProvider = SimpleServiceProviderSerializer.readServiceProviderFromFile(fileName);
        if (serviceProvider != null) {
            displayServiceProviderInfo(serviceProvider);
        } else {
            System.err.println("无法读取ServiceProvider对象");
        }
    }

    /**
     * 读取并显示Requirement对象
     */
    private static void readAndDisplayRequirement(String fileName) {
        Requirement requirement = SimpleServiceProviderSerializer.readRequirementFromFile(fileName);
        if (requirement != null) {
            displayRequirementInfo(requirement);
        } else {
            System.err.println("无法读取Requirement对象");
        }
    }

    /**
     * 读取并显示TestCase对象
     */
    private static void readAndDisplayTestCase(String fileName) {
        TestCase testCase = SimpleServiceProviderSerializer.readTestCaseFromFile(fileName);
        if (testCase != null) {
            displayTestCaseInfo(testCase);
        } else {
            System.err.println("无法读取TestCase对象");
        }
    }

    /**
     * 显示Requirement的详细信息
     */
    private static void displayRequirementInfo(Requirement requirement) {
        System.out.println("\n=== Requirement 信息 ===");
        System.out.println("标题: " + requirement.getTitle());
        System.out.println("描述: " + requirement.getDescription());
        System.out.println("标识符: " + requirement.getIdentifier());
        System.out.println("关于URI: " + requirement.getAbout());
        
        if (requirement.getCreated() != null) {
            System.out.println("创建时间: " + requirement.getCreated());
        }
        
        if (requirement.getModified() != null) {
            System.out.println("修改时间: " + requirement.getModified());
        }
        
        if (requirement.getCreator() != null && !requirement.getCreator().isEmpty()) {
            System.out.println("创建者: " + requirement.getCreator().iterator().next());
        }
        
        if (requirement.getContributor() != null && !requirement.getContributor().isEmpty()) {
            System.out.println("贡献者数量: " + requirement.getContributor().size());
        }
        
        System.out.println("\n=== Requirement读取完成 ===");
    }

    /**
     * 显示TestCase的详细信息
     */
    private static void displayTestCaseInfo(TestCase testCase) {
        System.out.println("\n=== TestCase 信息 ===");
        System.out.println("标题: " + testCase.getTitle());
        System.out.println("描述: " + testCase.getDescription());
        System.out.println("标识符: " + testCase.getIdentifier());
        System.out.println("关于URI: " + testCase.getAbout());
        
        if (testCase.getCreated() != null) {
            System.out.println("创建时间: " + testCase.getCreated());
        }
        
        if (testCase.getModified() != null) {
            System.out.println("修改时间: " + testCase.getModified());
        }
        
        if (testCase.getCreator() != null && !testCase.getCreator().isEmpty()) {
            System.out.println("创建者: " + testCase.getCreator().iterator().next());
        }
        
        if (testCase.getContributor() != null && !testCase.getContributor().isEmpty()) {
            System.out.println("贡献者数量: " + testCase.getContributor().size());
        }
        
        System.out.println("\n=== TestCase读取完成 ===");
    }
}