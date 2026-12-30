package com.Loops;

import java.util.*;

public class CountEvenAndOdd {
	static Scanner sc = new Scanner(System.in);

	static void evenAndOdd(int Num) {
		int evenCount = 0;
		int oddCount = 0;
		while (Num > 0) {
			int digit = Num % 10;

			if (digit % 2 == 0 && digit != 0) {
				evenCount++;
			} else {
				oddCount++;
			}
			Num = Num / 10;
		}

		System.out.println("Even digits in the Num are : " + evenCount);
		System.out.println("Odd digits in the Num are : " + oddCount);

	}

	public static void main(String[] args) {
		System.out.println("Enter the Num");
		int Num = sc.nextInt();
		evenAndOdd(Num);

	}

}
