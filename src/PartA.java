
import java.util.Arrays;

public class PartA {

    static double calculateBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException("Invalid reading");
        }

        double bill = 0;

        // First 100 units are free.
        if (units > 100) {
            bill += Math.min(units - 100, 100) * 2.25;
        }

        // 201 to 400 units: Rs 4.50 per unit.
        if (units > 200) {
            bill += Math.min(units - 200, 200) * 4.50;
        }

        // Above 400 units: Rs 6.00 per unit.
        if (units > 400) {
            bill += (units - 400) * 6.00;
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
                        "%d units -> Rs %.1f%n",
                        units, bill
                );

            } catch (IllegalArgumentException e) {
                System.out.println(
                        units + " units -> " + e.getMessage()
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

        // Find the second-highest distinct mark.
        int secondHighest = Integer.MIN_VALUE;

        for (int mark : marks) {
            if (mark < highest && mark > secondHighest) {
                secondHighest = mark;
            }
        }

        System.out.println("\nMARKS ARRAY OPERATIONS");

        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Above average: " + aboveAverage);
        System.out.println("Second highest: " + secondHighest);

        // Reverse the original array in place.
        for (int i = 0; i < marks.length / 2; i++) {

            int temp = marks[i];

            marks[i] = marks[marks.length - 1 - i];

            marks[marks.length - 1 - i] = temp;
        }

        System.out.println("Reversed: " + Arrays.toString(marks));
    }

    public static void main(String[] args) {

        electricityBilling();

        marksOperations();
    }
}
