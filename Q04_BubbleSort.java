import java.util.Arrays;

public class Q04_BubbleSort {
    public static void main(String[] args) {
        int[] arr = {100, 200, 30, 40, 50, 70};

//        int [] arr = {30, 40, 50, 70, 100, 200};

        int n = arr.length;
        boolean swapped = false;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // If no swapping happened → already sorted
            if (!swapped) break;
        }
        System.out.println(Arrays.toString(arr));
    }
}
