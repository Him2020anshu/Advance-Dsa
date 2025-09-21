public class suffix {
    public static void main(String[] args) {
        int[] arr = {6, 4, 5, -3, 2, 8};
        int n = arr.length;
        int[] res = new int[n];

        res[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            res[i] = res[i + 1] + arr[i];
        }

        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}
