import java.util.Arrays;

public class Q06_CountEvenOdd {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 3, 5, 7};

        var result = Arrays.stream(arr).filter(n -> n % 2 == 0).toArray();
        System.out.println(Arrays.toString(result));
    }
}
