import java.util.*;

public class Q10_RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {100, 30, 50, 40, 40, 70};
        Set<Integer> set = new LinkedHashSet<>();

        for (Integer num : arr) {
            set.add(num);
        }
        System.out.println(set);

    }
}
