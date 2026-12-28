package Linear_search;

import java.util.Arrays;

public class Search2DArray {

    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 99, 6},
            {7, 8, 9}
        };
        int target = 9;
        int[] ans = search(arr, target); // format of return value {row,col}
        System.out.println(Arrays.toString(ans));

        int max = max_search(arr);
        System.out.println(max);

    }

    static int[] search(int[][] arr, int target) {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                int element = arr[row][col];
                if (element == target) {
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1, -1};
    }

    static int max_search(int[][] arr) {
        int ans = Integer.MIN_VALUE;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                int element = arr[row][col];
                if (element > ans) {
                    ans = element;
                }
            }
        }
        return ans;
    }
}
