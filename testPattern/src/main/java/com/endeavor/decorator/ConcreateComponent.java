package com.endeavor.decorator;

public class ConcreateComponent implements Component{
    @Override
    public void operation() {
        System.out.println("ConcreateComponent is doing somthing");
    }
}
