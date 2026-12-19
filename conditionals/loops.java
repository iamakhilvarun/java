package conditionals;

import java.util.Scanner;

public class loops {

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("please enter the numbers you want to print:");
        int n = obj.nextInt();

        // print numbers from 1 to n
        // for loop
        for (int i = 0; i <= n; i++) {
            // System.out.print(i + " ");
            System.out.println("Hello world");
        }

        // while loop
        /*
            syntax:
            while(condition){
            //body
            // increment
        }

         */
        int num = 1;
        while (num<=5) {
            System.out.println(num);
            num+=1;
        }

        obj.close();

        /* Note - use for loop when you know how many times the loop is going to run
                 use while loop when you dont know how many times the loop is going to run    
        */  

        // Do while syntax
        /*
            do {

            }
            while(Condition);
        */
        int num2=1;
        do { // first it will excute the 'do' 
            System.out.println(num2);
            num2++;
        }
        while(num2<=5);// then it will check the while condition if true then then loops terminates if false then it continues

        // Note - the loop is going to excute atleast once
    }
}
