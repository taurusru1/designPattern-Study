package com.endeavor.factoryMethod.impl.resourceFactory;

import com.endeavor.factoryMethod.impl.resourceFactory.impl.ClassPathResourceLoader;
import com.endeavor.factoryMethod.impl.resourceFactory.impl.DefaultResourceLoader;
import com.endeavor.factoryMethod.impl.resourceFactory.impl.FileResourceLoader;
import com.endeavor.factoryMethod.impl.resourceFactory.impl.HttpResourceLoader;
import com.endeavor.factoryMethod.impl.simpleFactory.Resource;
import com.endeavor.factoryMethod.impl.simpleFactory.ResourceFactory;
import com.endeavor.factoryMethod.impl.simpleFactory.ResourceLoadException;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ResourceLoader {
    /**
     * 
     * @param url file://   http://  https:// classpath:// ftp://
     * @return
     */
    
    //private IResourceLoader resourceLoader;
    
    private static Map<String,IResourceLoader> resourceLoaderCache = new HashMap<String,IResourceLoader>(8);
    
    static{
        //方案二
//        resourceLoaderCache.put("http",new HttpResourceLoader());
//        resourceLoaderCache.put("file",new FileResourceLoader());
//        resourceLoaderCache.put("classpath",new ClassPathResourceLoader());
//        resourceLoaderCache.put("default",new DefaultResourceLoader());
        
        //方案三 终极方案 加载配置文件到缓存
        //1.完全
        InputStream inputStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("resourceLoader.properties");
        //定义一个properties  Map<String,String>
        Properties properties = new Properties();
        try {
            properties.load(inputStream);
            for (Map.Entry<Object, Object> entry : properties.entrySet()) {
                String key = entry.getKey().toString();
                Class<?> clazz = Class.forName(entry.getValue().toString());
                Object loader = clazz.getConstructor().newInstance();
                resourceLoaderCache.put(key, (IResourceLoader) loader);
            }
        } catch (IOException | ClassNotFoundException | NoSuchMethodException | InstantiationException |
                 IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    public Resource load(String url){
        //根据URL获取前缀
        String prefix = getPrefix(url);

        //方案一
//        if("http".equals(prefix)){
//            // ..发起请求下载资源... 可能很复杂
//            resourceLoader = new HttpResourceLoader();
//        } else if ("file".equals(prefix)) {
//            // ..建立流，做异常处理等等
//            resourceLoader = new FileResourceLoader();
//        } else if ("classpath".equals(prefix)) {
//            // ...
//            resourceLoader = new ClassPathResourceLoader();
//        } else {
//            resourceLoader = new DefaultResourceLoader();
//        }
//        return resourceLoader.load(url);
            
        //方案二
        return ResourceLoader.resourceLoaderCache.get(prefix).load(url);
        
       
    }
    

    /**
     * 根据url获取前缀
     * @param url
     * @return
     */
    private String getPrefix(String url) {
        if(url== null || "".equals(url) || !url.contains(":")){
            throw  new ResourceLoadException("传入的资源不合法");
        }

        String[] split = url.split(":");
        String prefix = split[0];
        return prefix;
    }
}
