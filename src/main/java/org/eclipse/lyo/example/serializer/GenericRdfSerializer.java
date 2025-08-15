package org.eclipse.lyo.example.serializer;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.rdf.model.Statement;
import org.apache.jena.rdf.model.StmtIterator;
import org.eclipse.lyo.oslc4j.provider.jena.OslcRdfXmlProvider;

/**
 * 泛型RDF序列化工具类，使用泛型减少代码重复
 * 支持任何OSLC对象的序列化和反序列化
 */
public class GenericRdfSerializer {

    private static final OslcRdfXmlProvider provider = new OslcRdfXmlProvider();

    /**
     * 将对象序列化为RDF/XML字符串
     * 
     * @param <T> 对象类型
     * @param object 要序列化的对象
     * @param clazz 对象的Class类型
     * @return RDF/XML字符串
     * @throws IOException 序列化失败时抛出
     */
    public static <T> String serializeToRdfXml(T object, Class<T> clazz) throws IOException {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            provider.writeTo(
                    object,                                             // 要序列化的对象
                    clazz,                                              // 对象类型
                    clazz,                                              // 泛型类型
                    null,                                               // 注解
                    jakarta.ws.rs.core.MediaType.APPLICATION_XML_TYPE, // 媒体类型
                    null,                                               // HTTP 头
                    outputStream                                        // 输出流
            );
            return outputStream.toString(StandardCharsets.UTF_8);
        }
    }

    /**
     * 从RDF/XML输入流反序列化为指定类型的对象
     * 
     * @param <T> 目标对象类型
     * @param inputStream RDF/XML输入流
     * @param clazz 目标对象的Class类型
     * @return 反序列化后的对象，失败时返回null
     */
    public static <T> T deserializeFromRdfXml(InputStream inputStream, Class<T> clazz) {
        try {
            @SuppressWarnings("unchecked")
            T result = (T) provider.readFrom(
                    (Class<Object>) (Class<?>) clazz,                   // 目标类型
                    clazz,                                              // 泛型类型
                    null,                                               // 注解
                    jakarta.ws.rs.core.MediaType.APPLICATION_XML_TYPE, // 媒体类型
                    null,                                               // HTTP头
                    inputStream                                         // 输入流
            );
            return result;
        } catch (Exception e) {
            System.err.println("RDF反序列化失败 (" + clazz.getSimpleName() + "): " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 从RDF/XML字符串反序列化为指定类型的对象
     * 
     * @param <T> 目标对象类型
     * @param rdfXmlContent RDF/XML字符串内容
     * @param clazz 目标对象的Class类型
     * @return 反序列化后的对象，失败时返回null
     */
    public static <T> T deserializeFromRdfXml(String rdfXmlContent, Class<T> clazz) {
        try (InputStream inputStream = new ByteArrayInputStream(rdfXmlContent.getBytes(StandardCharsets.UTF_8))) {
            return deserializeFromRdfXml(inputStream, clazz);
        } catch (IOException e) {
            System.err.println("创建输入流失败: " + e.getMessage());
            return null;
        }
    }

    /**
     * 从RDF文件读取并反序列化为指定类型的对象
     * 
     * @param <T> 目标对象类型
     * @param filePath RDF文件路径
     * @param clazz 目标对象的Class类型
     * @return 反序列化后的对象，失败时返回null
     */
    public static <T> T readFromFile(String filePath, Class<T> clazz) {
        try {
            System.out.println("正在从文件读取 " + clazz.getSimpleName() + ": " + filePath);

            // 检查文件是否存在
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("文件不存在: " + filePath);
                return null;
            }

            // 使用FileInputStream读取文件
            try (FileInputStream fis = new FileInputStream(file)) {
                T result = deserializeFromRdfXml(fis, clazz);

                if (result != null) {
                    System.out.println("成功从文件读取 " + clazz.getSimpleName() + " 对象");
                } else {
                    System.err.println(clazz.getSimpleName() + " 反序列化返回null对象");
                }

                return result;
            }

        } catch (Exception e) {
            System.err.println("读取 " + clazz.getSimpleName() + " 文件失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 将RDF内容保存到文件
     * 
     * @param rdfContent RDF/XML内容
     * @param fileName 文件名
     * @throws IOException 保存失败时抛出
     */
    public static void saveRdfToFile(String rdfContent, String fileName) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write(rdfContent.getBytes(StandardCharsets.UTF_8));
        }
        System.out.println("RDF内容已保存到文件: " + fileName);
    }

    /**
     * 序列化对象并保存到文件
     * 
     * @param <T> 对象类型
     * @param object 要序列化的对象
     * @param clazz 对象的Class类型
     * @param fileName 文件名
     * @throws IOException 序列化或保存失败时抛出
     */
    public static <T> void serializeAndSaveToFile(T object, Class<T> clazz, String fileName) throws IOException {
        String rdfXml = serializeToRdfXml(object, clazz);
        saveRdfToFile(rdfXml, fileName);
    }

    /**
     * 尝试自动检测RDF文件类型并反序列化
     * 支持的类型：ServiceProvider, Requirement, TestCase
     * 
     * @param filePath RDF文件路径
     * @return 反序列化后的对象，失败时返回null
     */
    public static Object autoDetectAndRead(String filePath) {
        System.out.println("\n=== 自动检测模式 ===");
        
        // 支持的类型列表
        Class<?>[] supportedTypes = {
            org.eclipse.lyo.oslc4j.core.model.ServiceProvider.class,
            org.eclipse.lyo.oslc.domains.rm.Requirement.class,
            org.eclipse.lyo.oslc.domains.qm.TestCase.class
        };
        
        for (Class<?> clazz : supportedTypes) {
            System.out.println("尝试读取为 " + clazz.getSimpleName() + "...");
            Object result = readFromFile(filePath, clazz);
            if (result != null) {
                return result;
            }
        }
        
        System.err.println("无法识别RDF文件类型或读取失败");
        return null;
    }

    /**
     * 从RDF/XML输入流反序列化为Map<String, Object>
     * 将RDF三元组转换为键值对映射
     * 
     * @param inputStream RDF/XML输入流
     * @return 包含RDF数据的Map，失败时返回null
     */
    public static Map<String, Object> deserializeToMap(InputStream inputStream) {
        try {
            // 创建Jena模型
            Model model = ModelFactory.createDefaultModel();
            model.read(inputStream, null, "RDF/XML");
            
            Map<String, Object> resultMap = new HashMap<>();
            
            // 遍历所有语句
            StmtIterator iter = model.listStatements();
            while (iter.hasNext()) {
                Statement stmt = iter.nextStatement();
                Resource subject = stmt.getSubject();
                Property predicate = stmt.getPredicate();
                RDFNode object = stmt.getObject();
                
                // 使用主语URI作为主键
                String subjectKey = subject.isAnon() ? "_:" + subject.getId() : subject.getURI();
                
                // 获取或创建主语对应的Map
                @SuppressWarnings("unchecked")
                Map<String, Object> subjectMap = (Map<String, Object>) resultMap.get(subjectKey);
                if (subjectMap == null) {
                    subjectMap = new HashMap<>();
                    resultMap.put(subjectKey, subjectMap);
                }
                
                // 添加属性值
                String predicateKey = predicate.getURI();
                Object value;
                
                if (object.isLiteral()) {
                    // 字面量值
                    value = object.asLiteral().getValue();
                } else if (object.isResource()) {
                    // 资源引用
                    Resource objResource = object.asResource();
                    value = objResource.isAnon() ? "_:" + objResource.getId() : objResource.getURI();
                } else {
                    value = object.toString();
                }
                
                subjectMap.put(predicateKey, value);
            }
            
            return resultMap;
            
        } catch (Exception e) {
            System.err.println("RDF反序列化为Map失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 从RDF/XML字符串反序列化为Map<String, Object>
     * 
     * @param rdfXmlContent RDF/XML字符串内容
     * @return 包含RDF数据的Map，失败时返回null
     */
    public static Map<String, Object> deserializeToMap(String rdfXmlContent) {
        try (InputStream inputStream = new ByteArrayInputStream(rdfXmlContent.getBytes(StandardCharsets.UTF_8))) {
            return deserializeToMap(inputStream);
        } catch (IOException e) {
            System.err.println("创建输入流失败: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * 从RDF文件读取并反序列化为Map<String, Object>
     * 
     * @param filePath RDF文件路径
     * @return 包含RDF数据的Map，失败时返回null
     */
    public static Map<String, Object> readFromFileAsMap(String filePath) {
        try {
            System.out.println("正在从文件读取RDF数据为Map: " + filePath);

            // 检查文件是否存在
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("文件不存在: " + filePath);
                return null;
            }

            // 使用FileInputStream读取文件
            try (FileInputStream fis = new FileInputStream(file)) {
                Map<String, Object> result = deserializeToMap(fis);

                if (result != null && !result.isEmpty()) {
                    System.out.println("成功从文件读取RDF数据为Map，包含 " + result.size() + " 个主语");
                } else {
                    System.err.println("RDF反序列化为Map返回空结果");
                }

                return result;
            }

        } catch (Exception e) {
            System.err.println("读取RDF文件为Map失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}