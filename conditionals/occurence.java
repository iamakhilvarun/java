package conditionals;

import java.util.Scanner;

public class occurence {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your number: ");
        int num = in.nextInt();
        System.out.println("The number you want to see which occur most: ");
        int occured = in.nextInt();
        int count = 0;
        while (num > 0) {
            int rem = num % 10;
            if (rem == occured) {
                count++;
            }
            num = num / 10;
        }
        System.out.println("the digits occured "+count+" times");

    }
}
