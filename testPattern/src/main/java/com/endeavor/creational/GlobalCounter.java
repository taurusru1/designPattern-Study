package com.endeavor.creational;

import java.util.concurrent.atomic.AtomicLong;

public class GlobalCounter {
    
    private AtomicLong atomicLong = new AtomicLong(0);
    private static final GlobalCounter instance = new GlobalCounter();
    //私有无参构造
    private GlobalCounter(){
        
    }
    
    public static GlobalCounter getInstance(){
        return instance;
    }
    public long getId(){
        return atomicLong.incrementAndGet();
    }
}
