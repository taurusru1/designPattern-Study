package com.endeavor.creational;

public class EagerSingleton {

    /**
     * 1.只有一个jvm全局唯一的实例
     */
    private static final EagerSingleton instance = new EagerSingleton();
    
    //2.为了避免别人随意创建，设置构造函数为私有
    private EagerSingleton(){
        
    }
    //3.暴露一个接口供别人调用
    public static EagerSingleton getInstance(){
        return instance;
    }
}
