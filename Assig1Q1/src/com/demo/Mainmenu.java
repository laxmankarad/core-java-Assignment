package com.demo;

import java.util.Scanner;

public class Mainmenu {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of students: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        Student[] students = new Student[n];

	        for (int i = 0; i < n; i++) {
	            System.out.println("\nEnter details for student " + (i+1));
	            System.out.print("ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();

	            System.out.print("Name: ");
	            String name = sc.nextLine();

	            System.out.print("M1: ");
	            double m1 = sc.nextDouble();

	            System.out.print("M2: ");
	            double m2 = sc.nextDouble();

	            System.out.print("M3: ");
	            double m3 = sc.nextDouble();

	            students[i] = new Student(id, name, m1, m2, m3);
	        }

	        int choice;
	        do {
	            System.out.println("\n===== MENU =====");
	            System.out.println("1. Display All Students");
	            System.out.println("2. Search by ID");
	            System.out.println("3. Search by Name");
	            System.out.println("4. Calculate GPA of Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");

	            choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {

	                case 1:
	                    for (Student s : students) {
	                        System.out.println("\n--- Student Details ---");
	                        s.display();
	                    }
	                    break;

	                case 2:
	                    System.out.print("Enter ID to search: ");
	                    int sid = sc.nextInt();
	                    boolean found = false;

	                    for (Student s : students) {
	                        if (s.getStudId() == sid) {
	                            s.display();
	                            found = true;
	                            break;
	                        }
	                    }

	                    if (!found) {
	                        System.out.println("Student not found!");
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter name to search: ");
	                    String sname = sc.nextLine();
	                    found = false;

	                    for (Student s : students) {
	                        if (s.getName().equalsIgnoreCase(sname)) {
	                            s.display();
	                            found = true;
	                        }
	                    }

	                    if (!found) {
	                        System.out.println("Student not found!");
	                    }
	                    break;

	                case 4:
	                    System.out.print("Enter ID to calculate GPA: ");
	                    sid = sc.nextInt();
	                    found = false;

	                    for (Student s : students) {
	                        if (s.getStudId() == sid) {
	                            double gpa = s.calculateGPA();
	                            System.out.println("GPA: " + gpa);
	                            found = true;
	                            break;
	                        }
	                    }

	                    if (!found) {
	                        System.out.println("Student not found!");
	                    }
	                    break;

	                case 5:
	                    System.out.println("Exiting program...");
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }

	        } while (choice != 5);

	        sc.close();
	    }
	}