package com.endeavor.decorator;

public class Main {
    public static void main(String[] args) {
        //创建一个原始对象
        Component component = new ConcreateComponent();
        //进行第一次装饰
         component = new ConcreteDecoratorA(component);

        //进行第二次装饰
        component = new ConcreteDecoratorB(component);
        
        component.operation();
    }
}
