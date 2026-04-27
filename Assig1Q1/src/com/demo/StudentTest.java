package com.demo;

import java.util.Scanner;

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[2];
        for (int i = 0; i < 2; i++) {
            System.out.println("Enter details for Student " + (i + 1));

            System.out.print("Enter Student Id: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter M1 marks: ");
            int m1 = sc.nextInt();

            System.out.print("Enter M2 marks: ");
            int m2 = sc.nextInt();

            System.out.print("Enter M3 marks: ");
            int m3 = sc.nextInt();

            students[i] = new Student(id, name, m1, m2, m3);
        }

        System.out.println("\nStudent Details:");
        System.out.println("____________");

        for (Student s : students) {
            s.display();
        }

        sc.close();
    }
}
