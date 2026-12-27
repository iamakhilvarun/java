package Array;

public class Max_And_Min {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(max(arr));
        System.out.println(min(arr));
        System.out.println(maxRange(arr, 2, 4));
        System.out.println(minRange(arr, 2, 4));
    }

    // imagine that array is not empty
    static int max(int[] arr) {
        if (arr.length == 0) {
            System.out.println("array is empty");
        }
        int maxVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }

    // imagine that array is not empty
    static int min(int[] arr) {
        if (arr.length == 0) {
            System.out.println("array is empty");
        }
        int minVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minVal) {
                minVal = arr[i];
            }
        }
        return minVal;
    }

    static int maxRange(int[] arr, int start, int end) {
        if (end > start) {
            return -1;
        }
        if (arr.length == 0) {
            System.out.println("array is empty");
        }
        int maxVal = arr[start];
        for (int i = start; i <= end; i++) {
            if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }

    static int minRange(int[] arr, int start, int end) {
        if (end > start) {
            return -1;
        }
        if (arr.length == 0) {
            System.out.println("array is empty");
        }
        int minVal = arr[start];
        for (int i = start; i <= end; i++) {
            if (arr[i] < minVal) {
                minVal = arr[i];
            }
        }
        return minVal;
    }
}
