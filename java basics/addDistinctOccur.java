import java.util.Arrays;
import java.util.Scanner;
public class addDistinctOccur{
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Sum= 0");
            scanner.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        Arrays.sort(arr);
        long sum = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                sum += arr[i];
            }
        }
        System.out.println("Sum= " + sum);
    }
}