import java.util.Arrays;
import java.util.Scanner;

public class CountTriangles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " positive integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();

        Arrays.sort(arr);

        int count = 0;

        // Fix the largest side at index i (from n-1 down to 2)
        for (int i = n - 1; i >= 2; i--) {
            int left = 0;
            int right = i - 1;

            while (left < right) {
                if (arr[left] + arr[right] > arr[i]) {
                    // All elements between left and right-1 also form a valid triangle with arr[right] and arr[i]
                    count += (right - left);
                    right--;
                } else {
                    left++;
                }
            }
        }

        System.out.println("Number of triangles: " + count);
    }
}