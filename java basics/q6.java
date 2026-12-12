import java.util.*;

class q6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();

        boolean b = isOdd(n);

        System.out.println(n + " is odd: " + b);

        
    }

    public static boolean isOdd(int n) {

        String s = Integer.toString(n);  
        char last = s.charAt(s.length() - 1); 

        if (last == '1' || last == '3' || last == '5' ||
            last == '7' || last == '9') {
            return true;
        }

        return false;
    }
}
