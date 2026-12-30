package Binary_search;

public class OrderAgnosticBS {

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 6, 7, 9, 12, 23, 34, 45};
        int target = 23;
        System.out.println(orderAgnosticBS(arr, target));
    }

    static int orderAgnosticBS(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            // find the middle element
            // int mid = (start + end) / 2; // it is possible that (start + end) would exceed the range of int in java 
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            // this is for ascending order
            if (isAsc) {

                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            // this is for decending order
             else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
