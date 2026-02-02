package week2;

public class Friday_Exercise2 {
    public static void main(String[] args) {

      int day = 1;
      double distanceToday = 10.0;
      double total = 0.0;

      do {
          total += distanceToday;

          System.out.printf("Day %d distance today = %.3f total = %.3f%n",
                  day, distanceToday, total);

          distanceToday *= 0.7;
          day++;

        } while (distanceToday > 0.1);
      }
    }