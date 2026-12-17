import java.util.Arrays;
import java.util.Scanner;
public class asg6q2 {
public static void main(String[] args) {
        int[] arr = {8, 5, 7, 4, 1, 6, 3, 2};
        int n = arr.length;
        Scanner sc = new Scanner(System.in);
        System.out.println("Initial MAX-Priority Queue: " + Arrays.toString(arr));
        System.out.print("Enter the index (0 to " + (n - 1) + ") of the element to increase: ");
        int i = sc.nextInt();
        if (i < 0 || i >= n) {
            System.out.println("Invalid index.");
            sc.close();
            return;
        }
        System.out.print("Enter the new key (must be >= " + arr[i] + "): ");
        int newKey = sc.nextInt();
        sc.close();
        // Step 1: Verify the new key is not smaller than the current key
        if (newKey < arr[i]) {
            System.out.println("Error: New key is smaller than the current key.");
            return;
        }
        // Step 2:Update the key
        arr[i] = newKey;
        // Step 3: Bubble up to restore the MAX-Heap property
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (arr[parent] < arr[i]) {
                int temp = arr[parent];
                arr[parent] = arr[i];
                arr[i] = temp;
                i = parent;
            } else {
                break;
            }
        }
        System.out.println("Updated MAX-Priority Queue: " + Arrays.toString(arr));
    }
}