package com.LogicTask2;
import java.util.Scanner;
public class program_22 {
		public static void main( String args []) {
			Scanner sc = new Scanner(System.in);

	        System.out.println("Enter the Side a:");
	        double a = sc.nextDouble();

	        System.out.println("Enter the Side b:");
	        double b = sc.nextDouble();

	        System.out.println("Enter the Side c:");
	        double c = sc.nextDouble();
	        
	        if(a > 0 && b > 0 && c > 0 
	        	&& a + b > c
	        	&& a + c > b
	        	&& b + c > a ) {
	        	System.out.println("Valid Triangle:");
	        }
	        else {
	        	System.out.println("Not a valid triangle:");
	        }
		}
}
