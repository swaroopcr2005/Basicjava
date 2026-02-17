package com.ClassMethod;

public class Factorial {
	public static void main(String[] args) {
		Factorial.fact(5);
	}

	private static void fact(int num) {
		int prob = 1;
		for (int i = 1; i <= num; i++) {
			prob = prob * i;
			System.out.println(prob);
		}

	}

}
