import java.util.*;
public class asg5q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n=sc.nextInt();
        System.out.println("Print numbers from 1 to 25");
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
            if (arr[i]>25||arr[i]<1)
            {
                break;
            }
        }
    Arrays.sort(arr);
    System.out.println("Enter the kth element keeping in mind k is smaller than or equal to n");
    int k=sc.nextInt();
    int ans=0;
    for(int i=0;i<n;i++)
    {
        ans=arr[k];
       
    }
     System.out.println(ans+ "is the kth element");
    }   
}
