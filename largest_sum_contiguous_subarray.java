public class largest_sum_contiguous_subarray {
    public static void main(String[] args) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {           // Start index of subarray
            for (int j = i; j < n; j++) {       // End index of subarray
                int currentSum = 0;
                for (int k = i; k <= j; k++) {  // Sum elements from i to j
                    currentSum += arr[k];
                }
                if (currentSum > maxSum) {
                    maxSum = currentSum;
                }
            }
        }
        System.out.println("Maximum subarray sum is: " + maxSum);
    }
}
