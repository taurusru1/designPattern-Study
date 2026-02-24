package com.endeavor.creational;

public class LazySingleton {
    
    //持有一个jvm全局的唯一实例
    private volatile static LazySingleton instance;
    //为了避免别人随意创建，要进行私有
    private LazySingleton() {
        
    }
    /**
     * 第一种方法直接在类上加锁，缺点就是每一个线程来了之后都会拿到锁这样会造成性能低
     */
//    //创建一个方法暴露在外面,供别人进行加载
//    public synchronized static LazySingleton getInstance(){
//        if(null == instance){
//            return  new LazySingleton();
//        }
//        return instance;
//    }

    /**
     * 第二种采用volatile
     */
    public  static LazySingleton getInstance(){
        if(null== instance){
            synchronized (LazySingleton.class){
                if(null== instance){
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }
}
