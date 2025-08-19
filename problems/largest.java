package com.problems;

public class largest {
	public static void large() {
		int num1=5,num2=16,num3=9;
		int max;
		if(num1>num2 &&num1>num3) {
			max=num1;
			}
		else if(num2>num3) {
			max=num2;
		}
		else {
			max=num3;
		}
		System.out.println("largest number is :"+max);
	}

	public static void main(String[] args) {
			large();
	}

}
