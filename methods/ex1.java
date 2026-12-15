public class ex1 {
    
    public static void main(String[] args) {
        int n = 5;
        printNumber(n);
    }

    public static void printNumber(int n) {
        if (n == 0) {   // base condition
            return;
        }
        System.out.println(n);
        printNumber(n - 1);
    }
}