package com.demo;

public class PrimeTable {
	    public static void main(String[] args) {

	        if (args.length != 3) {
	            System.out.println("Please enter exactly 3 numbers");
	            return;
	        }

	        for (int i = 0; i < args.length; i++) {
	            int num = Integer.parseInt(args[i]);

	            if (isPrime(num)) {
	                System.out.println("Number " + num + " is Prime. Table:");
	                printTable(num);
	            } else {
	                System.out.println("Number " + num + " is NOT Prime.");
	                System.out.println("After dividing by 10: " + (num / 10.0));
	            }
	            System.out.println("----------------------");
	        }
	    }
	    public static boolean isPrime(int n) {
	        if (n <= 1)
	            return false;

	        for (int i = 2; i <= n / 2; i++) {
	            if (n % i == 0)
	                return false;
	        }
	        return true;
	    }

	    public static void printTable(int n) {
	        for (int i = 1; i <= 10; i++) {
	            System.out.println(n + " * " + i + " = " + (n * i));
	    }
	}
}
