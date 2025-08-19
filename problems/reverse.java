package com.problems;

public class reverse {
	public static void stringReverse() {
		String str="ajay";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println("Reversed string is :"+rev);
	}

	public static void main(String[] args) {
		stringReverse();
	}

}
