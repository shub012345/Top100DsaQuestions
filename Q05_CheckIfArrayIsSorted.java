public class Q05_CheckIfArrayIsSorted {
    public static void main(String[] args) {
        int[] arr = {100, 30, 40, 50, 70};

        boolean sorted = true;
        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i - 1] > arr[i]) {
                System.out.println("Not sorted");
                sorted = false;
                break;
            }
        }
        if (sorted) {
            System.out.println("Sorted");
        }
    }
}
