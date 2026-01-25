import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Q18_DuplicateElement {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 10, 50};

        Map<Integer, Integer> hashMap = new HashMap<>();

       Arrays.stream(arr)
                .forEach(n -> hashMap.put(n, hashMap.getOrDefault(n, 0) + 1));

       var result =hashMap.entrySet().stream().filter(n->n.getValue()>1).map(m->m.getKey()).collect(Collectors.toList());

//

        System.out.println(result);
    }
}
