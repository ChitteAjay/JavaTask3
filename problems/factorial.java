package com.problems;

public class factorial {
	public static void fact() {
		int num=4;
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
		}
		System.out.println("Factorial of given number is :"+fact);
	}

	public static void main(String[] args) {
fact();
	}

}
