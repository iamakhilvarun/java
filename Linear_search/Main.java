package Linear_search;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        //input
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element" + i);
            arr[i] = sc.nextInt();
        }
        // output
         System.out.println(Arrays.toString(arr));

        // // serach1 call
        // int ans=search(arr, 5);
        // System.out.println(ans);

        // serach2 call
        // int ans = search2(arr, 5);
        // System.out.println(ans);

        // serach3 call
        boolean ans = search3(arr, 5);
        System.out.println(ans);

        sc.close();
    }

    // Search the array: Return the index if item found
    // else return -1
    static int search(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        // if the target is not found
        return Integer.MAX_VALUE;
    }

    // Search the array: Return the element if item found
    // else return -1
    static int search2(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }
        // if the target is not found
        return Integer.MAX_VALUE;
    }

    // Search the array: Return true/false if item found
    // else return -1
    static boolean  search3(int[] arr, int target) {
        if (arr.length == 0) {
            return false;
        }
        for (int element : arr) {
            if (element == target) {
                return true;
            }
        }
        // if the target is not found
        return false;
    }
}
