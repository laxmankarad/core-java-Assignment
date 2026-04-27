package com.demo;

import java.util.*;
enum Grade {
 DISTINCTION(80, 100),
 FIRST(65, 79),
 SECOND(50, 64),
 PASS(40, 49),
 FAIL(0, 39);

 private int min;
 private int max;

 Grade(int min, int max) {
     this.min = min;
     this.max = max;
 }

 public int getMin() {
     return min;
 }

 public int getMax() {
     return max;
}

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     System.out.println("Available Grades: DISTINCTION, FIRST, SECOND, PASS, FAIL");
     System.out.print("Enter grade: ");

     String input = sc.nextLine().toUpperCase();

     try {
         Grade g = Grade.valueOf(input);

         System.out.println("Grade: " + g);
         System.out.println("Minimum Marks: " + g.getMin());
         System.out.println("Maximum Marks: " + g.getMax());

     } catch (IllegalArgumentException e) {
         System.out.println("Invalid Grade Entered!");
     }

     sc.close();
 }
}
