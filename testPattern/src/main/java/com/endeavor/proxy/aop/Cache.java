package com.endeavor.proxy.aop;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class Cache {
    
    private static Map<String,String> map = new ConcurrentHashMap<String,String>(256);
    
    public static String get(String key){
        return map.get(key);
    }
    
    public static void put(String key,String value){
        map.put(key,value);
    }    
}
