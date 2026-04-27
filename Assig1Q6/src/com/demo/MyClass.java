package com.demo;


import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface CustomAnnotation {
}
class MyClass {

    @CustomAnnotation
    public void method1() {
        System.out.println("Method1 executed");
    }

    public void method2() {
        System.out.println("Method2 executed");
    }

    @CustomAnnotation
    public void method3() {
        System.out.println("Method3 executed");
    }

    public void method4() {
        System.out.println("Method4 executed");
    }

    public static void main(String[] args) {

        MyClass obj = new MyClass();
        Method[] methods = MyClass.class.getDeclaredMethods();

        System.out.println("Invoking Annotated Methods:\n");

        for (Method m : methods) {

            if (m.isAnnotationPresent(CustomAnnotation.class)) {
                try {
                    m.invoke(obj);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        System.out.println("\nMethods NOT Annotated:\n");

   
        for (Method m : methods) {
            if (!m.isAnnotationPresent(CustomAnnotation.class)) {
                System.out.println(m.getName());
            }
        }
    }
}
