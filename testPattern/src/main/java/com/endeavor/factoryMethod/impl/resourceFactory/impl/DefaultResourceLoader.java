package com.endeavor.factoryMethod.impl.resourceFactory.impl;

import com.endeavor.factoryMethod.impl.resourceFactory.IResourceLoader;
import com.endeavor.factoryMethod.impl.simpleFactory.Resource;

public class DefaultResourceLoader implements IResourceLoader {
    @Override
    public Resource load(String url) {
        //中间省略复杂业务逻辑
        return new Resource(url);
    }
}
