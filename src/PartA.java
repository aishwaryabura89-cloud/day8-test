
import java.util.Arrays;

public class PartA {

    // Example slab rates; replace with the assessment's
    // actual specified rates if they differ.
    static double calculateBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException("Invalid reading");
        }

        double bill = 0;

        if (units <= 100) {
            bill = 0;
        } else if (units <= 200) {
            bill = (units - 100) * 2.25;
        } else if (units <= 300) {
            bill = 100 * 2.25 + (units - 200) * 3.50;
        } else if (units <= 400) {
            bill = 100 * 2.25 + 100 * 3.50
                    + (units - 300) * 5.00;
        } else {
            bill = 100 * 2.25 + 100 * 3.50
                    + 100 * 5.00 + (units - 400) * 6.00;
        }

        return bill;
    }

    static void electricityBilling() {

        int[] readings = {80, 150, 350, 500, -20};

        System.out.println("ELECTRICITY BILLING");

        for (int units : readings) {
            try {
                double bill = calculateBill(units);

                System.out.printf(
                        "Units: %d | Bill: %.2f%n",
                        units, bill
                );

            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Units: " + units + " | " + e.getMessage()
                );
            }
        }
    }

    static void marksOperations() {

        int[] marks = {72, 45, 91, 60, 88, 35, 77};

        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;

        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }

            sum += mark;
        }

        double average = (double) sum / marks.length;

        int aboveAverage = 0;

        for (int mark : marks) {
            if (mark > average) {
                aboveAverage++;
            }
        }

        int secondHighest = Integer.MIN_VALUE;

        for (int mark : marks) {
            if (mark < highest && mark > secondHighest) {
                secondHighest = mark;
            }
        }

        int[] reversed = marks.clone();

        for (int i = 0; i < reversed.length / 2; i++) {
            int temp = reversed[i];

            reversed[i] = reversed[reversed.length - 1 - i];

            reversed[reversed.length - 1 - i] = temp;
        }

        System.out.println("\nMARKS ARRAY OPERATIONS");

        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Above average: " + aboveAverage);
        System.out.println("Second highest: " + secondHighest);
        System.out.println("Reverse: " + Arrays.toString(reversed));
    }

    public static void main(String[] args) {

        electricityBilling();

        marksOperations();
    }
}

