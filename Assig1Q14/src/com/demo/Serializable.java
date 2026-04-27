package com.demo;

import java.io.*;
import java.util.*;

class Student implements Serializable {
    int studId;
    String name;
    String degree;
    String email;

    public Student(int studId, String name, String degree, String email) {
        this.studId = studId;
        this.name = name;
        this.degree = degree;
        this.email = email;
    }

    public String toString() {
        return studId + " | " + name + " | " + degree + " | " + email;
}

    @SuppressWarnings("unchecked")
	public static void main(String[] args) {

        ArrayList<Student> list = null;

        try {
            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream("students.dat"));

      
            list = (ArrayList<Student>) ois.readObject();

            ois.close();

        } catch (IOException e) {
            System.out.println("Error reading file!");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found!");
        }

    
        if (list != null) {
            System.out.println("\nStudent Records:");
            for (Student s : list) {
                System.out.println(s);
            }
        } else {
            System.out.println("No data found!");
        }
    }
}
