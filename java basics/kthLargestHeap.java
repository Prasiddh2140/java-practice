import java.util.Scanner;

public class kthLargestHeap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements (n): ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter k (1 to " + n + "): ");
        int k = sc.nextInt();
        sc.close();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k.");
            return;
        }

        // 1. CREATE-HEAP (Build Max-Heap)
        for (int start = (n / 2) - 1; start >= 0; start--) {
            int i = start;
            while (true) {
                int largest = i;
                int left = 2 * i + 1;
                int right = 2 * i + 2;

                if (left < n && arr[left] > arr[largest]) {
                    largest = left;
                }
                if (right < n && arr[right] > arr[largest]) {
                    largest = right;
                }

                if (largest != i) {
                    int temp = arr[i];
                    arr[i] = arr[largest];
                    arr[largest] = temp;
                    i = largest;
                } else {
                    break;
                }
            }
        }

        // 2. Delete-Element (Extract-Max) k - 1 times
        int heapSize = n;
        for (int count = 0; count < k - 1; count++) {
            // Move last element to root and shrink heap size
            arr[0] = arr[heapSize - 1];
            heapSize--;

            // Max-Heapify from root (index 0)
            int i = 0;
            while (true) {
                int largest = i;
                int left = 2 * i + 1;
                int right = 2 * i + 2;

                if (left < heapSize && arr[left] > arr[largest]) {
                    largest = left;
                }
                if (right < heapSize && arr[right] > arr[largest]) {
                    largest = right;
                }

                if (largest != i) {
                    int temp = arr[i];
                    arr[i] = arr[largest];
                    arr[largest] = temp;
                    i = largest;
                } else {
                    break;
                }
            }
        }

        // 3. The root is now the kth largest element
        System.out.println(k + "th largest element is: " + arr[0]);
    }
}