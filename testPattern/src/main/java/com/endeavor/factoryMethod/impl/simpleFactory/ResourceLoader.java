package com.endeavor.factoryMethod.impl.simpleFactory;

public class ResourceLoader {
    /**
     * 
     * @param url file://   http://  https:// classpath:// ftp://
     * @return
     */
    
    public Resource load(String url){
        //根据URL获取前缀
        String prefix = getPrefix(url);
        //根据前缀获取不同的资源
        return ResourceFactory.create(url,prefix);
       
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
