package com.endeavor.proxy.cacheProxy;

public class Main {

    public static void main(String[] args) {
        DataQuery data = new CachingDataQueryProxy();

        String result1 = data.query("value1");
        System.out.println(result1);


        String result2= data.query("value1");
        System.out.println(result2);

        String result3 = data.query("value2");
        System.out.println(result1);
    }
}
