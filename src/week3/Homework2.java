package week3;
//import java.util.Scanner;

public class Homework2 {
    public static int countDivisible(int n) {
        int count = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % n == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countDivisible(2));
        System.out.println(countDivisible(5));
        System.out.println(countDivisible(7));
        System.out.println(countDivisible(13));
    }
}
