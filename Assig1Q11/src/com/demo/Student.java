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

    public String toCSV() {
        return studId + "," + name + "," + degree + "," + email;
    }

    public String toString() {
        return studId + " " + name + " " + degree + " " + email;
}

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit (Save to CSV)");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

             
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Degree: ");
                    String degree = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    list.add(new Student(id, name, degree, email));
                    System.out.println("Student added.");
                    break;

            
                case 2:
                    System.out.println("\nStudent List:");
                    for (Student s : list) {
                        System.out.println(s);
                    }
                    break;

          
                case 3:
                    try {
                        FileWriter fw = new FileWriter("students.csv");

                    
                        fw.write("ID,Name,Degree,Email\n");

                        for (Student s : list) {
                            fw.write(s.toCSV() + "\n");
                        }

                        fw.close();
                        System.out.println("Data saved to students.csv");
                    } catch (IOException e) {
                        System.out.println("Error writing file");
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}