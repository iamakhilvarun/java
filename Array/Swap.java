package Array;

import java.util.Arrays;

public class Swap {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        // swap(arr,1,2);
        // System.out.println(Arrays.toString(arr));
        Reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    // works for both even and odd number of elements in array
    static void Reverse(int[] arr) {
        // using two pointer method
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            //swap function call
            swap(arr, start, end);
            start++;
            end--;
        }
    }

}
