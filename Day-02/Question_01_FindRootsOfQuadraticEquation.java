/*
 6. Quadratic Equation Roots Nature and Value Finder
Scenario
Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (bb - 4a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
Discriminant: D = bb - 4a*c (with a != 0).
Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
Problem Requirement
Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
Sample Input
Coefficients: a = 1, b = -5, c = 6
Sample Output
Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00
 */

import java.util.Scanner;

public class Question_01_FindRootsOfQuadraticEquation {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int b = sc.nextInt();
      int c = sc.nextInt();

      int d = (b*b)-(4*a*c);

      if (d<0) {
        System.out.println("No Real Roots");
      }
      else if (d==0) {
        int root = (int) (-b + Math.sqrt(d))/2;
        System.out.println("One Repeated Root: " + root);

      }
      else{
        int root_1 = (int) (-b + Math.sqrt(d))/2;
        int root_2 = (int) (-b - Math.sqrt(d))/2;
        System.out.println("Root 1 : "+ root_1);
        System.out.println("Root 2 : "+ root_2);
      }

    }
}
