package Linear_search;

public class Findmin {

    public static void main(String[] args) {
        int arr[] = {18, 12, -7, 3, 14, 28};
        System.out.println(minimum(arr));
    }
    // assuming the arr != 0
    // return the minimum value in array
    static int minimum(int[] arr) {
        int ans = arr[0];// start with index 0
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i];
            }
        }
        return ans;
    }
}
