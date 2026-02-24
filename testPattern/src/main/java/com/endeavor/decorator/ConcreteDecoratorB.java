package com.endeavor.decorator;

public class ConcreteDecoratorB extends Decorator{
    
    public ConcreteDecoratorB(Component component) {
        super(component);
    }

    @Override
    public void operation() {
        System.out.println("第二次装饰开始");
        super.operation();
        System.out.println("第二次装饰结束");
    }
}
