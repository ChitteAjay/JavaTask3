package com.problems;

public class charcter {
	public static void vowelOrConsonent() {
		char ch='e';
		if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u') {
			System.out.println(ch +" is a vowel");
		}
		else
		{
			System.out.println(ch+" not a vowel");
		}
	}

	public static void main(String[] args) {
		vowelOrConsonent();
	}

}
