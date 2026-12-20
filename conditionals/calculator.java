package conditionals;

import java.util.Scanner;

public class calculator {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int result = 0;
        System.out.println("What operations you want to do: ");
        System.out.println("1.Addition --> +");
        System.out.println("2.substarction--> -");
        System.out.println("3.multiplication --> *");
        System.out.println("4.Divide --> /");
        System.out.println("5.Remainder --> %");
        System.out.println("6.Exit");
        char op = in.next().trim().charAt(0);
        if (op == '+' || op == '-' || op == '*' || op == '/' || op == '%') {
            System.out.println("Enter the two the numbers: ");
            int num1 = in.nextInt();
            int num2 = in.nextInt();
            if (op == '+') {
                result = num1 + num2;
            } else if (op == '-') {
                result = num1 - num2;
            } else if (op == '*') {
                result = num1 * num2;
            } else if (op == '/') {
                result = num1 / num2;
            } else if (op == '%') {
                if (num2 != 0) {
                    result = num1 % num2;
                } else {
                    System.out.println("Cannot divide with Zero!");
                }
            } else if (op == '6') {
                System.out.println("Exiting the program");
            } else {
                System.out.println("Invalid opertion");
            }
        }
        System.out.println("The Result is: " + result);
        in.close();
    }
}
