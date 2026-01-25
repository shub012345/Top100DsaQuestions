import java.util.Arrays;

public class Q17_RotateAnArray {
    public static void main(String[] args) {
        int [] a = {10, 20, 30, 40, 50};
        int n = a.length;
        int element = 3;


        System.out.println(element);

         reverse(a,0, n-1);
        reverse(a,0, element-1);
        String result=   reverse(a,element,n-1);

        System.out.println(result);


    }
    public static String reverse(int [] arr,int start, int end){

       while(start<end){
           int  temp = arr[start];
           arr[start]=arr[end];
           arr[end]  = temp;
           start++;
           end--;
       }

       return  Arrays.toString(arr);

    }
}
