import java.util.Scanner;
public class ElementFrequencyNested {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in the array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        // Outer loop picks every number from 1 to n
        for (int i = 1; i <= n; i++) {
            int count = 0;
            // Inner loop counts how many times 'i' appears in arr
            for (int j = 0; j < n; j++) {
                if (arr[j] == i) {
                    count++;
                }
            }

            System.out.print("{" + i + ":" + count + "}");
            if (i < n) {
                System.out.print(",");
            }
        }
    }
}