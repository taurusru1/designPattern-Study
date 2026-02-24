package com.endeavor.singleton;

import cn.hutool.core.lang.Singleton;

/**
 * 静态内部类单例模式
 */
public class InnerSingleton {
    //写一个静态内部类，里面实例化对象
    private static class SingletonHolder {
        private static final InnerSingleton INSTANCE = new InnerSingleton();
    }
    
    //私有化构造器
    private InnerSingleton() {
    }
    
    //提供一个对外暴露的接口
    public static InnerSingleton getInstance() {
        return SingletonHolder.INSTANCE;
    }
    
    
}
