import java.util.Arrays;
class reduceArray {
    public static void main(String args[]) {
        int arr[] = {5, 1, 1, 1, 2, 3, 5}; // Or {2, 3, 4, 5, 6}
        int iteration = 1;
        while (true) {
            // 1. Find the smallest positive element
            int minPositive = Integer.MAX_VALUE;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0 && arr[i] < minPositive) {
                    minPositive = arr[i];
                }
            }

            if (minPositive == Integer.MAX_VALUE) {
                break;
            }

            // 2. Subtract minPositive and count non-zero elements left
            int nonZeroCount = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0) {
                    arr[i] -= minPositive;
                    if (arr[i] > 0) {
                        nonZeroCount++;
                    }
                }
            }
            // 3. Collect remaining positive elements (or [0] if none remain)
            int[] remaining;
            if (nonZeroCount == 0) {
                remaining = new int[]{0};
            } else {
                remaining = new int[nonZeroCount];
                int idx = 0;
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] > 0) {
                        remaining[idx++] = arr[i];
                    }
                }
            }
            System.out.println("After Iteration " + iteration + " : " + nonZeroCount
                    + " corresponds to " + Arrays.toString(remaining) + " after subtraction");
            iteration++;
        }
    }
}