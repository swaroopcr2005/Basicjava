package com.Loops.StarPatterns;

public class SquareMatrix {
	public static void main(String[] args) {

		/*
		 * for(int i=1;i<=3;i++) System.out.print("*"); System.out.println();
		 * 
		 * 
		 * for(int i=1;i<=3;i++) System.out.print("*"); System.out.println();
		 * 
		 * 
		 * for(int i=1;i<=3;i++) System.out.print("*"); System.out.println();
		 * 
		 * System.out.println();
		 * 
		 */
		int n = 10;
		for (int row = 1; row <= n; row++) {
			for (int j = 1; j <= n; j++) {
				System.out.print("*");
			}
			System.out.println();

		}
	}

}
