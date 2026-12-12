import java.util.Scanner;

public class TowerOfHanoi {
    public static void solveHanoi(int n, char source, char auxiliary, char destination) {
        if (n <= 0) {
            return;
        }
        if (n == 1) {
            System.out.println("Move disk 1 from rod " + source + " to rod " + destination);
            return;
        }

        // Move top n-1 disks from source to auxiliary rod
        solveHanoi(n - 1, source, destination, auxiliary);

        // Move the nth (largest) disk from source to destination rod
        System.out.println("Move disk " + n + " from rod " + source + " to rod " + destination);

        // Move the n-1 disks from auxiliary to destination rod
        solveHanoi(n - 1, auxiliary, source, destination);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of disks (N): ");
        int n = scanner.nextInt();
        scanner.close();

        // A = First (leftmost) rod, B = Middle rod, C = Third (rightmost) rod
        solveHanoi(n, 'A', 'B', 'C');
    }
}