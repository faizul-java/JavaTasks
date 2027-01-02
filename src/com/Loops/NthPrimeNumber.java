package com.Loops;

import java.util.Scanner;

public class NthPrimeNumber {

	static void nthPrime(int n) {

		int count = 0;
		int num = 1;

		while (count < n) {

			num++;

			int factors = 0;

			for (int i = 1; i <= num; i++) {

				if (num % i == 0) {
					factors++;
				}
			}

			if (factors == 2) {
				count++;
			}
		}

		System.out.println(num);
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter position:");
		int n = sc.nextInt();

		nthPrime(n);
	}
}