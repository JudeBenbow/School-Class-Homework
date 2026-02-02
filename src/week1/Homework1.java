package week1;

import java.util.Scanner;

public class Homework1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int totalLength = 0;
        String word = "";

        System.out.println("Enter words one at a time. Type 'done' to finish.");

        while (true) {
            System.out.print("Enter a word: ");
            word = input.next();

            if (word.equalsIgnoreCase("done")) {
                break;
            }

            totalLength += word.length();
        }

        System.out.println("Total length of all words: " + totalLength);
    }
}