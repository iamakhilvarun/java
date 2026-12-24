package functions;

import java.util.Scanner;

public class Sum {

    public static void main(String[] args) {
        // sum();
        // int ans=sum2();
        // System.out.println("the ans is: "+ans);

        int answer = sum3(1,2);
        System.out.println("the answer is: "+answer);
    }

    // this prints whatever in the 
    static int sum2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1 number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter the 2 number: ");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        sc.close();
        
        return sum;
        // After return the functions end and nothing will excutes
    }

    static void sum() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1 number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter the 2 number: ");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum is: " + sum);

        sc.close();
    }

    static int sum3(int num1,int num2){
            int sum = num1+num2;
            return sum;
    }
}
