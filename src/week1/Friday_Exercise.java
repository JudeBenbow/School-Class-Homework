package week1;

import java.util.Scanner;

public class Friday_Exercise {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input 3 integers
        System.out.print("Enter first integer: ");
        int a = input.nextInt();

        System.out.print("Enter second integer: ");
        int b = input.nextInt();

        System.out.print("Enter third integer: ");
        int c = input.nextInt();

        // Check increasing
        if (a <= b && b <= c && !(a == b && b == c)) {
            System.out.println("increasing");
        }
        // Check decreasing
        else if (a >= b && b >= c && !(a == b && b == c)) {
            System.out.println("decreasing");
        }
        //Otherwise neither
        else {
            System.out.println("Neither");
        }
    }
}
