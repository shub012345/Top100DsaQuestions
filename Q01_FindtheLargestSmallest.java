public class Q01_FindtheLargestSmallest {
    public static void main(String[] args) {
        int[] arr = {100, 200, 30, 40, 50, 70};


        int smallest = arr[0];
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) smallest = arr[i];
            if (arr[i] > largest) largest = arr[i];
        }
        System.out.println(smallest);
        System.out.println(largest);


    }
}
