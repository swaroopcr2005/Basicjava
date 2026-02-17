package com.Loops.StarPatterns;

import java.util.Scanner;

public class RightArrow {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		// System.out.println("enetr how amny stars:");
//    int n=s.nextInt();
		int n = 11;
		int m = n / 2;
		int space = 0;
		int s1;

		for (int row1 = 0; row1 < n; row1++)

		{
			if (row1 <= m) {
				space = (m - row1);
				s1 = row1 + 1;
			} else {
				s1 = n - row1;
				space++;
			}

			for (int j1 = 1; j1 <= space; j1++) {
				System.out.print(" ");
			}

			for (int i = 1; i <= s1; i++) {
				System.out.print("*");
			}

			System.out.println();
		}

	}

}
