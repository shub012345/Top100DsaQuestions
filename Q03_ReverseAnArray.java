import java.util.Arrays;

public class Q03_ReverseAnArray {
    public static void main(String[] args) {
        int[] arr = {100, 200, 30, 40, 50, 70};

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        System.out.println(Arrays.toString(arr));
    }
}
