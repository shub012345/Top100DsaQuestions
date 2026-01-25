import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Q14_MergeTwoArrays {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int[] b = {60 , 70, 80, 90, 100};
        int [] c = new int[a.length+b.length];


        List<Integer> list = new LinkedList<>();
        for(int i=0; i<a.length; i++){
              c[i]  = a[i];
        }
        for(int i=0; i<b.length; i++){
            c[a.length+i]  = b[i];
        }

        System.out.println(Arrays.toString(c));

    }
}
