package com.demo;

import java.io.*;
import java.util.*;

class Student {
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

    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("students.csv"));
            String line;

          
            br.readLine();

         
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String degree = data[2];
                String email = data[3];

                list.add(new Student(id, name, degree, email));
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file!");
        }
        System.out.println("\nStudent Records:");
        for (Student s : list) {
            System.out.println(s);
        }
    }
}