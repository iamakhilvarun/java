package functions;

import java.util.Arrays;

public class VarArgs {

    public static void main(String[] args) {
        // fun(2, 3, 45, 66, 73, 6, 321, 54, 9);
        multiple(2, 3, "Akhil","kumar","varun");
    }

    static void multiple(int a, int b, String ...v){

    }

    static void fun(int... v) { // ...v means we can pass n number of arguments of the data type int or string ,bool etc.
        System.out.println(Arrays.toString(v));
    }
}
