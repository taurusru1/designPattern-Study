package com.endeavor.singleton;

import cn.hutool.core.lang.Singleton;

public class EnumSingleton {
    //定义一个无参构造
    private EnumSingleton(){};
    //设置一个枚举
    public static enum SingletonEnum{
        //定义出枚举
        ENUM_SINGLETON;
        //枚举里面设置一个私有实例
        private EnumSingleton instance = null;
        //枚举内 构建实例化
        private SingletonEnum(){
            instance = new EnumSingleton();
        }
        //定义一个暴露出来的接口
        private EnumSingleton getInstance(){
            return instance;
        }
    }
}
