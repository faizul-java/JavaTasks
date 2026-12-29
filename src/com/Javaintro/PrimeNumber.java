package com.Javaintro;

import java.util.*;

public class PrimeNumber {
	static Scanner sc = new Scanner(System.in);

	static void isPrime(int num) {
		int count = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				count++;
			}

		}
		if (count == 2) {
			System.out.println("prime ");

		} else {
			System.out.println("Not Prime");

		}

	}

	public static void main(String[] args) {
		System.out.println("Enter the Number");
		int num = sc.nextInt();
		isPrime(num);

	}

}
