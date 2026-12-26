package Array;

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

        int[][] arr = {
            {1, 2, 3}, // 0 th index
            {4, 5}, // 1 th index
            {6, 7, 8, 9} // 2 th index
        };

        //input
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }
}
