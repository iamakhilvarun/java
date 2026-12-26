package Array;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimension {

    public static void main(String[] args) {
        /*
            1 2 3
            4 5 6
            7 8 9
         */
        Scanner sc = new Scanner(System.in);
        // int[][] arr = new int[3][]; // numbers of rows should be written but we can leave the column blank

        // int[][] arr = {
        //     {1, 2, 3}, // 0 th index
        //     {4, 5}, // 1 th index
        //     {6, 7, 8, 9} // 2 th index
        // };


        int[][] arr = new int[3][2];
        //input
        for (int row = 0; row < arr.length; row++) {
            // for each col every row
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = sc.nextInt();
            }
        }
        // Display
        // for (int row = 0; row < arr.length; row++) {
        //     for (int col = 0; col < arr[row].length; col++) {
        //         System.out.print(arr[row][col] + " ");
        //     }
        //     System.out.println();
        // }

        // for(int row = 0; row<arr.length;row++){
        //     System.out.println(Arrays.toString(arr[row]));
        // }

        for(int[] a:arr){
            System.out.println(Arrays.toString(a));
        }

    }

}
