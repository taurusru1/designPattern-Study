package com.endeavor.factoryMethod.impl.resourceFactory;

import com.endeavor.factoryMethod.impl.simpleFactory.Resource;

public interface IResourceLoader {
    
    Resource load(String url);
}
