import java.util.Arrays;

public class Q15_InsertanElementAtSpecificPos {
//Initially I can not able to do it
    // the logic is traverse before position , insert element traverse rest
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int element = 25;
        int position = 2;

        int[] newArr = new int[arr.length + 1];

        // Copy elements before position
        for (int i = 0; i < position; i++) {
            newArr[i] = arr[i];
        }

        // Insert element
        newArr[position] = element;

        // Shift remaining elements
        for (int i = position; i < arr.length; i++) {
            newArr[i + 1] = arr[i];
        }

        System.out.println(Arrays.toString(newArr));
    }
}
