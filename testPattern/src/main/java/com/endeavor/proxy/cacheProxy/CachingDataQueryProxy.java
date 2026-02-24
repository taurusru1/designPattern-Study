package com.endeavor.proxy.cacheProxy;

import java.util.HashMap;
import java.util.Map;

public class CachingDataQueryProxy implements DataQuery{
    
    //传入代理对象，代理谁传入谁
    private final DatabaseDataQuery databaseDataQuery;
    
    //定义一个缓存
    private final Map<String, String> cache = new HashMap<String, String>();
    
    //设置构造函数，屏蔽被代理对象
    public CachingDataQueryProxy() {
        databaseDataQuery = new DatabaseDataQuery();
    }

    //对被代理方法做增强
    @Override
    public String query(String queryKey) {
        //查询缓存，命中则返回
        if(cache.get(queryKey) != null){
            System.out.println("缓存查询到,走缓存");
            return cache.get(queryKey);
        }
        //未命中，查询数据库
        System.out.println("未命中，调用被代理者查询数据库");
        String data = databaseDataQuery.query(queryKey);
        cache.put(queryKey, data);
        return data;
    }
}
