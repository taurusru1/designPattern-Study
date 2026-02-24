package com.endeavor.creational;

import java.io.Serializable;

public class DclSingleton implements Serializable {
    
    private  static DclSingleton instance;
    
    private DclSingleton() {
        //升级版本，--》不要让别人通过反射创建私有化构造器
        if(instance!=null){
            throw new RuntimeException("该对象是单例的");
        }
    }
    
    public static DclSingleton getInstance(){
        if(instance == null){
            synchronized (DclSingleton.class){
                if(instance == null){
                    instance = new DclSingleton();
                }
            }
            
        }
        return instance;
    }
    
    public Object readResolve(){
        return instance;
    }
}
