import java.util.Arrays;

public class Q12_CopyOneArrayIntoAnother {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = new int [a.length];

           for(int i=0; i<a.length; i++){
                    b[i]  = a[i];
           }

        System.out.println(Arrays.toString(b));

//           diff approaches
      //  System.arraycopy(a, 0, b, 0, a.length);

//        int[] a = {1, 2, 3};
//        int[] b = Arrays.copyOf(a, a.length);
    }
}
