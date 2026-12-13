import java.util.Arrays;
import java.util.Scanner;

public class SelectionSortDescending {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();

        // Selection Sort in non-increasing (descending) order
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            // Find the index of the largest element in the remaining unsorted subarray
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // Swap the found maximum element with the first unsorted element
            if (maxIndex != i) {
                int temp = arr[i];
                arr[i] = arr[maxIndex];
                arr[maxIndex] = temp;
            }
        }

        System.out.println("Sorted in non-increasing order: " + Arrays.toString(arr));
    }
}