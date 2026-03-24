import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Task 1: Declare array
        int[] dataPoints = new int[100];

        // Task 2: Fill array with random numbers (1–100)
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        // Task 3: Display values
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i] + " | ");
        }

        // Task 4: Sum and average
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }

        double avg = (double) sum / dataPoints.length;

        System.out.println("\nThe sum of the array is: " + sum);
        System.out.println("The average of the array is: " + avg);

        // Task 5: User input
        int searchVal = SafeInput.getRangedInt(in, "Enter an integer to search for", 1, 100);

        // Task 6: Count occurrences
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal) {
                count++;
            }
        }

        System.out.println("The value " + searchVal + " was found " + count + " times.");

        // Task 7: Find first occurrence
        int searchVal2 = SafeInput.getRangedInt(in, "Enter another number to search for", 1, 100);

        boolean found = false;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal2) {
                System.out.println("The value " + searchVal2 + " was found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The value " + searchVal2 + " was not found in the array.");
        }

        // Task 8: Find min and max
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }

            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }

        System.out.println("The minimum value is: " + min);
        System.out.println("The maximum value is: " + max);

        // Task 9: Method call
        System.out.println("Average from method: " + getAverage(dataPoints));
    }

    // Task 9 method
    public static double getAverage(int values[]) {
        int sum = 0;

        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }

        return (double) sum / values.length;
    }
}