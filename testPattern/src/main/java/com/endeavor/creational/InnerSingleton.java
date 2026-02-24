package com.endeavor.creational;

public class InnerSingleton {
    
    //私有化构造起
    private InnerSingleton() {}
    
    //对外提供暴露方法
    public static InnerSingleton getinstance(){
        return InnerSingletonHolder.instance;
    }
    
    //写一个静态内部类，里面实例化外部类
    //特性：类加载的时机，只有在第一次调用的时候才会被加载
    //实例会在内部类被加载，(调用getInstance时)被调用
    private static class InnerSingletonHolder{
        private static final InnerSingleton instance = new InnerSingleton();
    }
}
