package com.endeavor.decorator;

public class ConcreteDecoratorA extends Decorator{
    
    public ConcreteDecoratorA(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("第一次装饰开始");
        super.operation();
        System.out.println("第一次装饰结束");
    }
}
