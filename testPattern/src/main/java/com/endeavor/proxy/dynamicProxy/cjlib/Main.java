package com.endeavor.proxy.dynamicProxy.cjlib;

import net.sf.cglib.proxy.Enhancer;

public class Main {
    public static void main(String[] args) {
        //通过cjib构建Enhance
        Enhancer enhancer = new Enhancer();
        //设置她的父类
        enhancer.setSuperclass(DatabaseDataQuery.class);
        //设置一个方法拦截器，来拦截方法
        enhancer.setCallback(new CacheMethodInterceptor());
        //创建代理类
        DatabaseDataQuery databaseDataQuery = (DatabaseDataQuery) enhancer.create();
        
        databaseDataQuery.query("key1");
        databaseDataQuery.query("key1");
        databaseDataQuery.query("key2");
    }
}
