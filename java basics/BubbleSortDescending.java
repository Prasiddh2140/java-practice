import java.util.Arrays;
import java.util.Scanner;

public class BubbleSortDescending {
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

        // Bubble Sort in non-increasing (descending) order
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                // Swap if the current element is smaller than the next element
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no swaps occurred in this pass, the array is already sorted
            if (!swapped) {
                break;
            }
        }

        System.out.println("Sorted in non-increasing order: " + Arrays.toString(arr));
    }
}