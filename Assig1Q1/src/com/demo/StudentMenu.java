package com.demo;

public class StudentMenu {
	private int studId;
    private String name;
    private double m1, m2, m3;
    private double gpa;
	public StudentMenu() {
		super();
	}
	public StudentMenu(int studId, String name, double m1, double m2, double m3, double gpa) {
		super();
		this.studId = studId;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.gpa = gpa;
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
	public double getM1() {
		return m1;
	}
	public void setM1(double m1) {
		this.m1 = m1;
	}
	public double getM2() {
		return m2;
	}
	public void setM2(double m2) {
		this.m2 = m2;
	}
	public double getM3() {
		return m3;
	}
	public void setM3(double m3) {
		this.m3 = m3;
	}
	public double getGpa() {
		return gpa;
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	@Override
	public String toString() {
		return "StudentMenu [studId=" + studId + ", name=" + name + ", m1=" + m1 + ", m2=" + m2 + ", m3=" + m3
				+ ", gpa=" + gpa + "]";
	}
}