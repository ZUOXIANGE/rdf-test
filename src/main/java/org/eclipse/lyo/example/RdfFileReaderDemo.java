package org.eclipse.lyo.example;

import org.eclipse.lyo.oslc4j.core.model.Service;
import org.eclipse.lyo.oslc4j.core.model.ServiceProvider;

/**
 * 演示如何从RDF文件读取ServiceProvider对象的独立程序
 */
public class RdfFileReaderDemo {

    public static void main(String[] args) {
        System.out.println("=== RDF文件读取演示 ===");
        
        // 检查命令行参数
        String fileName = "sample-serviceprovider.rdf";
        if (args.length > 0) {
            fileName = args[0];
        }
        
        System.out.println("正在读取RDF文件: " + fileName);
        
        // 使用SimpleServiceProviderSerializer中的方法读取文件
        ServiceProvider serviceProvider = SimpleServiceProviderSerializer.readServiceProviderFromFile(fileName);
        
        if (serviceProvider != null) {
            displayServiceProviderInfo(serviceProvider);
        } else {
            System.err.println("无法读取ServiceProvider对象");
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
}