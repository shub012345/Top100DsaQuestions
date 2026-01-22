public class Q09_FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6, 7};

        int n = arr.length + 1;
        int sum = 0;
        int expectedSum = n * (n + 1) / 2;

        for (int i = 0; i < n - 1; i++) {
            sum = arr[i] + sum;
        }

        int missingnum = expectedSum - sum;
        System.out.println(missingnum);

    }
}
