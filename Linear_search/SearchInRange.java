package Linear_search;

import java.util.Arrays;
import java.util.Scanner;

public class SearchInRange {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        //input
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element " + i);
            arr[i] = sc.nextInt();
        }
        // output
        System.out.println(Arrays.toString(arr));

        int ans=in_range(arr, 1, 1, 5);
        System.out.println(ans);

        sc.close();
    }

    static int in_range(int[] arr, int target, int start, int end) {
        if (arr.length == 0) {
            return -1;
        }

        for (int i = start; i <= end; i++) {
            int element = arr[i];
            if (element == target) {
                return element;
            }
        }
        // if the target is not found
        return -1;
    }

}
