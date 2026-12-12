import java.util.*;

public class q7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        int min = arr[0];
        int maxCount = 1;
        int minCount = 1;
        int maxFirstPos = 0;
        int minLastPos = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxCount = 1;
                maxFirstPos = i;
            } 
            else if (arr[i] == max) {
                maxCount++;
            }
            if (arr[i] < min) {
                min = arr[i];
                minCount = 1;
                minLastPos = i;
            } 
            else if (arr[i] == min) {
                minCount++;
                minLastPos = i;
            }
        }
        System.out.println("Maximum = " + max);
        System.out.println("Maximum count = " + maxCount);
        System.out.println("Maximum first position = " + maxFirstPos);

        System.out.println("Minimum = " + min);
        System.out.println("Minimum count = " + minCount);
        System.out.println("Minimum last position = " + minLastPos);

        sc.close();
    }
}