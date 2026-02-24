package com.endeavor.proxy.aop;

import org.springframework.stereotype.Component;

@Component
public class DatabaseDataQuery implements DataQuery {

    @Override
    public String query(String queryKey) {
        // 查询数据库并返回结果
        return "Result from database: " + queryKey;
    }
}
