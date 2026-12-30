package Binary_search;

// Celing is the smallest element in array greater or = to that of target element


      public class Celing {

        public static void main(String[] args) {
            int[] arr = {2, 3, 5, 6, 7, 9, 12, 23, 34, 45};
            int target = 24;
            System.out.println(celing(arr, target));
        }

        static int celing(int[] arr, int target) {
            // but what if the target element is greater than the last element in the sorted array
            if (target > arr.length - 1) {
                return -1;
            }
            int start = 0;
            int end = arr.length - 1;
            while (start <= end) {
                int mid = start + (end - start) / 2;

                if (arr[mid] < target) {
                    start = mid + 1;
                } else if (arr[mid] > target) {
                    end = mid - 1;
                } else {
                    return mid;
                }
            }
            return start;
        }
    }