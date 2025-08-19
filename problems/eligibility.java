package com.problems;

public class eligibility {
	public static void eligibilityForVote() {
		int age=18;
		if(age>=18) {
			System.out.println("Eligible to vote");
		}
		else {
			System.out.println("Not eligible");
		}
	}

	public static void main(String[] args) {
		eligibilityForVote();
	}

}
