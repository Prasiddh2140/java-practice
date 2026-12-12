import java.util.Scanner;

public class deciToHex {
    public static void main(String[] args) {
        int n;

        // First call: read input from user
        if (args.length == 0) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a decimal integer: ");
            n = scanner.nextInt();
            scanner.close();

            if (n == 0) {
                System.out.println("0");
                return;
            }
            if (n < 0) {
                System.out.print("-");
                n = Math.abs(n);
            }
        } else {
            // Recursive calls: parse the passed number
            n = Integer.parseInt(args[0]);
            if (n == 0) {
                return;
            }
        }

        // Recurse using main itself
        main(new String[]{ String.valueOf(n / 16) });

        // Print hex digit as stack unwinds
        int remainder = n % 16;
        if (remainder < 10) {
            System.out.print(remainder);
        } else {
            System.out.print((char) ('A' + (remainder - 10)));
        }
    }
}