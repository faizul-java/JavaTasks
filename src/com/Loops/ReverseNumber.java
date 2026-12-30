package com.Loops;
import java.util.*;

public class ReverseNumber {
	static void reverseNumber(int n) {
		int rev = 0;
		while(n>0) {
			int digit = n%10;
			rev = rev*10 +digit;
			 n = n/10;
		}
		System.out.println(rev);
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		reverseNumber(n);


	}

}
