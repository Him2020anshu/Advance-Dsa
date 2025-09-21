public class unique_element {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4};
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                arr[count++] = arr[i];
            }
        }
        arr[count++] = arr[arr.length - 1];
        System.out.println(count);
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
