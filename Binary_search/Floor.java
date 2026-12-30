package Binary_search;


// Floor is the greatest element in the array of smallest or = to that of the target
public class Floor {
      public static void main(String[] args) {
        int[] arr = {2, 3, 5, 6, 7, 9, 12, 23, 34, 45};
        int target = 24;
        System.out.println(floor(arr, target));
    }

    static int floor(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] < target) {
                start = mid + 1;
            } else if(arr[mid] > target){
                end = mid - 1;
            }
            else{
                return mid;
            }
        }
        return end;
    }
}
