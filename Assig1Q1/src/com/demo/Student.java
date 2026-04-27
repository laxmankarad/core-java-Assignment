package com.demo;

public class Student {
	    private int studId;
	    private String name;
	    private int m1, m2, m3;
		public Student() {
			super();
		}
		public Student(int studId, String name, int m1, int m2, int m3) {
			super();
			this.studId = studId;
			this.name = name;
			this.m1 = m1;
			this.m2 = m2;
			this.m3 = m3;
		}
			public Student(int id, String name2, double m12, double m22, double m32) {
		}
			public void display() {
		        System.out.println("Student Id: " + studId);
		        System.out.println("Name: " + name);
		        System.out.println("M1: " + m1);
		        System.out.println("M2: " + m2);
		        System.out.println("M3: " + m3);
		    }
		public int getStudId() {
			return studId;
		}
		public void setStudId(int studId) {
			this.studId = studId;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getM1() {
			return m1;
		}
		public void setM1(int m1) {
			this.m1 = m1;
		}
		public int getM2() {
			return m2;
		}
		public void setM2(int m2) {
			this.m2 = m2;
		}
		public int getM3() {
			return m3;
		}
		public void setM3(int m3) {
			this.m3 = m3;
		}
		@Override
		public String toString() {
			return "Student [studId=" + studId + ", name=" + name + ", m1=" + m1 + ", m2=" + m2 + ", m3=" + m3 + "]";
		}
		public void display1() {
		        System.out.println("Student Id: " + studId);
		        System.out.println("Name: " + name);
		        System.out.println("M1: " + m1);
		        System.out.println();
		        System.out.println("M2: " + m2);
		        System.out.println("M3: " + m3);
		        System.out.println("----------------------");
			
		}
		public double calculateGPA() {
			System.out.println("CalculateGPA");
			return 0;
		}
}
