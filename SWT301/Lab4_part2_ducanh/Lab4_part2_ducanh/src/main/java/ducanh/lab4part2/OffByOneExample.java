package ducanh.lab4part2;

public class OffByOneExample {
    public static int sum(int[] arr) {
        int total = 0;
        for (int i = 0; i <= arr.length; i++) {
            total += arr[i];
        }
        return total;
    }
}
