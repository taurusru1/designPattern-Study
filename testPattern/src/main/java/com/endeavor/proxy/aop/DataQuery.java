package com.endeavor.proxy.aop;

import org.springframework.stereotype.Component;

@Component
public interface DataQuery {

    String query(String queryKey);
}
