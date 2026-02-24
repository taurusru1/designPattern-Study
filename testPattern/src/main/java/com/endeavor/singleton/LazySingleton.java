package com.endeavor.singleton;

/**
 * 懒汉式：比较懒，在累加在的额时候不会自动创建实例，需要在调用这个接口的时候才会继续创建实例
 * 优点：可进行 延迟加载
 */
public class LazySingleton {
    
    private static LazySingleton instance;
    
    private LazySingleton(){}
    
    private static LazySingleton getInstance(){
        if(instance==null){
            instance = new LazySingleton();            
        }
        return instance;
    }
}
