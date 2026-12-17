import java.util.Arrays;
import java.util.Scanner;

public class HeapSortDescending {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements (n): ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " positive integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        // 1. Build Min-Heap
        for (int start = (n / 2) - 1; start >= 0; start--) {
            int i = start;
            while (true) {
                int smallest = i;
                int left = 2 * i + 1;
                int right = 2 * i + 2;

                if (left < n && arr[left] < arr[smallest]) {
                    smallest = left;
                }
                if (right < n && arr[right] < arr[smallest]) {
                    smallest = right;
                }

                if (smallest != i) {
                    int temp = arr[i];
                    arr[i] = arr[smallest];
                    arr[smallest] = temp;
                    i = smallest;
                } else {
                    break;
                }
            }
        }

        // 2. Repeatedly swap the root (minimum) with the last element and Min-Heapify
        for (int end = n - 1; end > 0; end--) {
            int temp = arr[0];
            arr[0] = arr[end];
            arr[end] = temp;

            // Min-Heapify the reduced heap of size 'end'
            int i = 0;
            while (true) {
                int smallest = i;
                int left = 2 * i + 1;
                int right = 2 * i + 2;

                if (left < end && arr[left] < arr[smallest]) {
                    smallest = left;
                }
                if (right < end && arr[right] < arr[smallest]) {
                    smallest = right;
                }

                if (smallest != i) {
                    int swap = arr[i];
                    arr[i] = arr[smallest];
                    arr[smallest] = swap;
                    i = smallest;
                } else {
                    break;
                }
            }
        }

        System.out.println("Sorted array (Descending): " + Arrays.toString(arr));
    }
}