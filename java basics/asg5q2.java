import java.util.*;
public class asg5q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of numbers that you are going to enter in both lists X and Y");
        int n=sc.nextInt();
        System.out.println("Enter elements in list X");
        int X[]=new int[n];
        for(int i=0;i<n;i++)
        {
            X[i]=sc.nextInt();
        }
        int Y[]=new int[n];
        System.out.println("Enter elements in list Y");
        for(int i=0;i<n;i++)
        {
            Y[i]=sc.nextInt();
        }
        System.out.println("Enter the value you want to check which is present as the diff between the elements of lists X and Y");
        int value=sc.nextInt();
        Arrays.sort(X);
        Arrays.sort(Y);
       for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (Math.abs(X[i] - Y[j]) == value) {
                    System.out.print("(" + X[i] + "," + Y[j] + ") ");
                }
            }
        }
    }
}