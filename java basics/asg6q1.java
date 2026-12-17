import java.util.*;
public class asg6q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of elements");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter"+n+"positive integers");
        boolean isMinHeap=true;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        //check every interval parent node from 0 to n/2-1
       for(int i=0;i<(n/2)-1;i++)
       {
        int left=2*i+1;
        int right=2*i+2;
        //if left child exists and is smaller than parent
        if(left<n && arr[i]>left)
        {
            isMinHeap=false;
            break;
        }
        if(right<n && arr[i]>right)
        {
            isMinHeap=false;
            break;
        }
       }
       System.out.println(isMinHeap?"Yes": "No");
    }
    
}
