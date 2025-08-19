package com.problems;

public class divisibilityl {
	public static void divisible() {
		int num=55;
		if(num%5==0 && num%11==0) {
			System.out.println("number is divisible by both 5 and 11");
			
		}
		else {
			System.out.println("not divisible");
		}
	}

	public static void main(String[] args) {
		divisible();
	}

}
