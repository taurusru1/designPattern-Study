package com.endeavor;


import com.endeavor.creational.DclSingleton;
import com.endeavor.creational.GlobalCounter;
import com.endeavor.creational.LazySingleton;
import lombok.extern.slf4j.Slf4j;
//import org.junit.Test;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.DatagramChannel;

@Slf4j
public class TestCreational {

//    @Test
//    public  void testGolbalCounter1() {
//        System.out.println("====== 开始测试单例模式 ======");
//
//        // ---------------------------------------------
//        // 测试点 1：获取第一个对象并使用
//        // ---------------------------------------------
//        GlobalCounter counter1 = GlobalCounter.getInstance();
//        System.out.println("第一次获取对象，调用 getId: " + counter1.getId());
//        System.out.println("再次调用 getId: " + counter1.getId());
//
//        // ---------------------------------------------
//        // 测试点 2：获取第二个对象
//        // ---------------------------------------------
//        System.out.println("\n====== 获取第二个对象 ======");
//        GlobalCounter counter2 = GlobalCounter.getInstance();
//        // 如果是单例，这里的 ID 应该接着上面的数字继续涨，而不是从 1 开始
//        System.out.println("第二次获取对象，调用 getId: " + counter2.getId());
//
//        // ---------------------------------------------
//        // 测试点 3：核心验证！判断是不是同一个对象
//        // ---------------------------------------------
//        System.out.println("\n====== 验证是否为同一个实例 ======");
//        // "==" 在比较对象时，比的是内存地址
//        if (counter1 == counter2) {
//            System.out.println("✅ 测试通过！两个对象内存地址相同，是单例！");
//        } else {
//            System.out.println("❌ 测试失败！是不同的对象！");
//        }
//    }
//    
//    @Test
//    public void testLazySingleton(){
//
//        System.out.println("LazySingleton.getInstance() == LazySingleton.getInstance() = " + (LazySingleton.getInstance() == LazySingleton.getInstance()));
//    }
//    
//    @Test
//    public void testReflact() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
//        Class<DclSingleton> clazz = DclSingleton.class;
//        Constructor<DclSingleton> constructor = clazz.getDeclaredConstructor();
//        constructor.setAccessible(true);
//
//        boolean flag = DclSingleton.getInstance() == constructor.newInstance();
//        log.info("flag->{}",flag);
//        
//    }
//    
//    @Test
//    public void testSerialize()  throws IOException, ClassNotFoundException {
//        //获取单例并且序列化
//        DclSingleton instance = DclSingleton.getInstance();
//        FileOutputStream fout = new FileOutputStream("C:\\Users\\32927\\Desktop\\designPatnner\\testPattern\\src\\test\\singleton.txt");
//        ObjectOutputStream out = new ObjectOutputStream(fout);
//        out.writeObject(instance);
//        
//        //将实例化反序列出来
//        FileInputStream inputStream = new FileInputStream("C:\\Users\\32927\\Desktop\\designPatnner\\testPattern\\src\\test\\singleton.txt");
//        ObjectInputStream put = new ObjectInputStream(inputStream);
//        Object o = put.readObject();
//        log.info("他们是同一个实例吗？{}",o == instance);
//    }
//    
    
}
