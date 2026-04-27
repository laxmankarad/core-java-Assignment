package com.demo;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class Ractangle {
	    int length, breadth;

	    public void Rectangle(int l, int b) {
	        length = l;
	        breadth = b;
	    }

	    public void area() {
	        System.out.println("Area = " + (length * breadth));
	    }

	    public void display(String name) {
	        System.out.println("Rectangle: " + name);
	    }
	}
	class Student {
	    String name;
	    int roll;

	    public Student(String n, int r) {
	        name = n;
	        roll = r;
	    }

	    public void show() {
	        System.out.println(name + " " + roll);
	    }

	    public void update(String n, int r) {
	        name = n;
	        roll = r;
	    }
	}
	class Friend {
	    String fname;

	    public Friend(String f) {
	        fname = f;
	    }

	    public void greet() {
	        System.out.println("Hello " + fname);
	    }

	    public void changeName(String newName) {
	        fname = newName;
	    }
	}
	class MyClass {

	    public void method1() {
	        System.out.println("Method1");
	    }

	    public void method2(int a) {
	        System.out.println("Method2: " + a);
	    }

	    public void method3(int a, int b) {
	        System.out.println("Method3: " + (a + b));
	    }

	    public void method4(int a, int b, int c) {
	        System.out.println("Method4: " + (a + b + c));
	    }
	    public void method5(int a, int b, int c, int d) {
	        System.out.println("Method5: " + (a + b + c + d));
	    }
	    public void method6(String a, String b, String c, String d) {
	        System.out.println("Method6: " + a + b + c + d);
	    }

	    public static void analyzeClass(Class<?> cls, Object obj) {
	        System.out.println("\nClass Name: " + cls.getName());

	        Method[] methods = cls.getDeclaredMethods();

	        for (Method m : methods) {
	            System.out.println("\nMethod Name: " + m.getName());

	            Parameter[] params = m.getParameters();
	            System.out.println("Parameter Count: " + params.length);

	            for (Parameter p : params) {
	                System.out.println("Parameter Name: " + p.getName());
	                System.out.println("Parameter Type: " + p.getType().getSimpleName());
	            }

	            if (params.length >= 3) {
	                try {
	                    Object[] arguments = new Object[params.length];
	                    for (int i = 0; i < params.length; i++) {
	                        if (params[i].getType() == int.class)
	                            arguments[i] = 1;
	                        else if (params[i].getType() == String.class)
	                            arguments[i] = "A";
	                    }

	                    System.out.println("Invoking method: " + m.getName());
	                    m.invoke(obj, arguments);

	                } catch (Exception e) {
	                    System.out.println("Error invoking method");
	                }
	            }
	        }
	    }

	    public static void main(String[] args) {

	        analyzeClass(Ractangle.class, new Object());
	        analyzeClass(Student.class, new Student("John", 1));
	        analyzeClass(Friend.class, new Friend("Alex"));
	        analyzeClass(MyClass.class, new MyClass());
	}
}
