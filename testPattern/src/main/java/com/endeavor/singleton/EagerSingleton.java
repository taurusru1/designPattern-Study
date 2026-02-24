package com.endeavor.singleton;

import cn.hutool.core.lang.Singleton;

/**
 * 饿汉式：比较饥饿，再类加载的时候就会自动进行创建实例
 */
public class EagerSingleton {
    //创建一个私有实例
    private static EagerSingleton instance =new EagerSingleton();
    //构造一个私有的无参构造
    private EagerSingleton(){}
    //创建一个暴露的实例
    public static EagerSingleton getInstance(){
        return instance;
    }
    
}
