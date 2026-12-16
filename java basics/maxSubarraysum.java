import java.util.Arrays;
import java.util.Scanner;

public class maxSubarraysum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Array must contain at least one element.");
            scanner.close();
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();

        int currentSum = arr[0];
        int maxSum = arr[0];

        // Track indices to also show which subarray produced maxSum
        int tempStart = 0;
        int bestStart = 0;
        int bestEnd = 0;

        for (int i = 1; i < n; i++) {
            // Decide whether to start fresh at arr[i] or extend the existing subarray
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                tempStart = i;
            } else {
                currentSum = currentSum + arr[i];
            }

            // Update global maximum if current subarray sum is greater
            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestStart = tempStart;
                bestEnd = i;
            }
        }

        System.out.println("Maximum Subarray Sum: " + maxSum);
        System.out.println("Subarray: " + Arrays.toString(Arrays.copyOfRange(arr, bestStart, bestEnd + 1)));
    }
}