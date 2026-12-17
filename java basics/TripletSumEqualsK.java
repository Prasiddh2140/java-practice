import java.util.Arrays;
import java.util.Scanner;

public class TripletSumEqualsK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " distinct positive integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum K: ");
        long k = sc.nextLong();
        sc.close();

        Arrays.sort(arr);
        boolean found = false;

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long sum = (long) arr[i] + arr[left] + arr[right];

                if (sum == k) {
                    found = true;
                    break;
                } else if (sum < k) {
                    left++;
                } else {
                    right--;
                }
            }

            if (found) {
                break;
            }
        }

        System.out.println(found ? "YES" : "NO");
    }
}