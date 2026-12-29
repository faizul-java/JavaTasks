package com.LabTask;

import java.util.*;

public class SumofDigit {
	static int sumOfDigit(int Num) {
		int sum = 0;
		int digit = 0;
		while (Num > 0) {
			digit = Num % 10;
			sum = sum + digit;
			Num = Num / 10;
		}

		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int Num = sc.nextInt();
		int Output = sumOfDigit(Num);
		System.out.println("Sum of the Given Digit is : " + Output);

	}

}
