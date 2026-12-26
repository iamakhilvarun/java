package functions;

import java.util.Scanner;

public class Questions {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean ans = isPrime(n);
        System.out.println(ans);

        boolean answer = isarmStrong(n);
        System.out.println(answer);
        in.close();

        for (int i = 0; i < 10000; i++) {
            if (isarmStrong(i)) {
                System.out.println(i);
            }
        }
    }

    // print all the 3-digits armstrong numbers
    static boolean isarmStrong(int n) {
        int original = n;
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            n = n / 10;
            int cube = rem * rem * rem;
            sum = sum + cube;
        }
        return sum == original;
    }

    // print True or False if number is prime
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }
            c++;
        }
        return c * c > n;
    }
}
