package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Input {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // array of primitives
        int[] arr = new int[5];
        arr[0] = 23;
        arr[1] = 54;
        arr[2] = 11;
        arr[3] = 98;
        arr[4] = 69;
        // [23,54,11,98,69]
        System.out.println(arr[3]);

        // Input using for loops
        // for (int i = 0; i < arr.length; i++) {
        //     arr[i] = sc.nextInt();
        // }

        // System.out.println(Arrays.toString(arr));

        // To display in array
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }

        // for (int num : arr) { // for every element in array print the element
        //     System.out.println(num + " "); // here num represents elements of the array
        //     }

        // array of objects
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++) {
            str[i] = sc.next();
        }
        System.out.println(Arrays.toString(str));
        
        // modify
        str[0] = "Akhil";
        System.out.println(Arrays.toString(str));
    }
}
