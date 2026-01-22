public class Q02_SecondlargestSecondSmallest {
    public static void main(String[] args) {

        int[] arr = {100, 200, 30, 40, 50, 70};


        int smallest = arr[0];
        int largest = arr[0];
        int secondsmallest = Integer.MAX_VALUE;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondsmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] > smallest && arr[i] < secondsmallest) {
                secondsmallest = arr[i];
            }
        }
        System.out.println(secondsmallest);

    }
}
