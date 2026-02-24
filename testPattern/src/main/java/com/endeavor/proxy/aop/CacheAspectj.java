package com.endeavor.proxy.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class CacheAspectj {
    
    //定义一个切点
    @Pointcut("execution(* com.endeavor.proxy.aop.DatabaseDataQuery.query(..))") 
    public void pointCut(){}
    
    //对切点做增强
    @Around("pointCut()")
    public String around(ProceedingJoinPoint joinPoint) throws Throwable{
        //获取到参数
        Object[] args = joinPoint.getArgs();
        String key = args[0].toString();
        
        //查询缓存,命中则返回
        String result = Cache.get(key);
        if(result != null){
            System.out.println("从缓存中查到");
            return result;
        }
        //未命中去数据库进行查询,实际上是调用被代理bean的方法
        result= joinPoint.proceed().toString();
        if(result != null){
            System.out.println("从数据库中查到");
            Cache.put(key,result);
        }
        return result;
    }
}
