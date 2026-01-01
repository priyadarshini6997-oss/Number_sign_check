package com.index;

import java.util.Scanner;

public class Number_sign {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int number;
		System.out.println("Enter a number");
		number = sc.nextInt();
		if(number>0) {
			System.out.println("It is a positive number");
		}else if(number<0) {
			System.out.println("It is a negative number");
		}else {
			System.out.println("Zero");
		}
		sc.close();
		
	}

}
