package Asses_10;

public class LeftRight {

    static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        if (k < 0) { // Right rotation
            k = n + k;
        }

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        int k = -2; // change to +2 for left rotate

        rotate(arr, k);

        for (int num : arr)
            System.out.print(num + " ");
    }
}
