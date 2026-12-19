package conditionals;
// The fibonacci numbers are in sequence like 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55...
// Every new number = Previous number + Number before previous.

import java.util.Scanner;

public class Fibonacci {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the nth number you want to find out:");

        int n = in.nextInt();
        int p = 0;//previous
        int i = 1;//current
        int count = 2;

        System.out.println("The n numbers of fibonnaci series are: ");
        while (count <= n) {
            int temp = i; // storing into the temp var
            i = i + p;
            System.out.print(i + " ");
            p = temp;
            count++;
        }
        System.out.println("\nthe nth fibonacci number is: " + i);
    }
}
