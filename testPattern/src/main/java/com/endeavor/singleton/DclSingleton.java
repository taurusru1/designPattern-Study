package com.endeavor.singleton;

/**
 * 双重检查锁
 * 思路 ；判断两次首先依照饿汉式进行发编写，编写完成后，在暴露出的接口中进行判断是否为空，为空则还要加锁
 */
public class DclSingleton {
    //创建一个加载实例
    private static DclSingleton instance;
    //创建一个无参构造
    private DclSingleton(){
        
    }
    //创建一个暴露出来的实例接口
    public static DclSingleton getInstance(){
        if(instance==null){
            synchronized (DclSingleton.class){
                if(DclSingleton.instance!=null){
                    instance=new DclSingleton();
                }
            }
        }
        return instance;
    }
}
