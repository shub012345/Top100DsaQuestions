import java.util.LinkedList;
import java.util.List;

public class Q19_CommonElement {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int [] brr= {6,7,1,2,9};

        List<Integer> list = new LinkedList<>();

        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<brr.length-1;j++){
                  if(arr[i]==brr[j]){
                      list.add(arr[i]);
                  }
            }
        }
        System.out.println(list);
    }
}
