package week2;

public class FirstWhile {

    public static void main(String[] args) {
        int x = 10;
        while (x < 12) {

            System.out.println(x++);
        }

        x = 10;
        do {
            System.out.println(x);
            x++;
        } while (x < 12);
    }
}

