  package com.LogicTask2;
import java.util.Scanner;
public class program_30 {
			
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = sc.nextInt();
		int reverse = 0;
		for(int i = 0; num != 0;) {
			int digit = num % 10 ;
			reverse = reverse * 10 + digit ;
			 num = num/ 10 ;
		}
		
		System.out.println("Reversed number is ="+reverse);
	
	}
}
