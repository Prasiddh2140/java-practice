import java.util.Scanner;

public class MissingNumberSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n (total range 1 to n): ");
        int n = scanner.nextInt();

        int[] arr = new int[n - 1];
        System.out.println("Enter " + (n - 1) + " elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();

        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        int missingNumber = (int) (expectedSum - actualSum);
        System.out.println("Missing number: " + missingNumber);
    }
}