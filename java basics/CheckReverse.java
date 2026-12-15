import java.util.Scanner;

public class CheckReverse {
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

        // 1. Find the first index from the left where order breaks
        int start = 0;
        while (start < n - 1 && arr[start] <= arr[start + 1]) {
            start++;
        }

        // If the array is already completely sorted
        if (start == n - 1) {
            System.out.println("True");
            return;
        }

        // 2. Find the first index from the right where order breaks
        int end = n - 1;
        while (end > 0 && arr[end] >= arr[end - 1]) {
            end--;
        }

        // 3. Reverse the subarray from start to end
        int left = start, right = end;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        // 4. Check if the entire array is now sorted
        boolean isSorted = true;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        }

        System.out.println(isSorted ? "True" : "False");
    }
}