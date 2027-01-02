package com.LabTask;

import java.util.Scanner;

public class NthPrime {
	static int nthPrime(int n) {
		int num = 1;
		int count = 0;
		while (count < n) {
			num++;
			int fact = 0;
			for (int i = 1; i <= num; i++) {
				if (num % i == 0) {
					fact++;
				}
				
				}
			if (fact == 2) {
				count++;
			}
		}
		return num;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number");
		int n = sc.nextInt();
		int result = nthPrime(n);
		System.out.println(result);
		sc.close();

	}

}
