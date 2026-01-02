 package com.LogicTask2;

import java.util.Scanner;

public class Triangle_Type {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Side a:");
        double a = sc.nextDouble();

        System.out.println("Enter the Side b:");
        double b = sc.nextDouble();

        System.out.println("Enter the Side c:");
        double c = sc.nextDouble();

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Not a valid triangle");
            return;
        }

        double perimeter = a + b + c;
        System.out.println("Perimeter = " + perimeter);

        if (a == b && b == c) {
            System.out.println("Triangle Type: Equilateral");
            double area = (Math.sqrt(3) / 4) * a * a;
            System.out.println("Area = " + area);
        }

        else if (a == b || b == c || a == c) {
            System.out.println("Triangle Type: Isosceles");

            double equal, base;

            if (a == b) {
                equal = a;
                base = c;
            } else if (b == c) {
                equal = b;
                base = a;
            } else {
                equal = a;
                base = b;
            }

            double area = (base / 4.0) *
                    Math.sqrt(4 * equal * equal - base * base);
            System.out.println("Area = " + area);
        }

        else {
            System.out.println("Triangle Type: Scalene");
            double s = perimeter / 2.0;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("Area = " + area);
        }

    }
}
