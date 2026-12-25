package functions;
import java.util.Arrays;
// Function overloading is when we write functions with same name but give different parameters 
public class Overloading {

    public static void main(String[] args) {
        // fun(67);
        // fun("Akhil");
        // int ans=add(1,2);
        // System.out.println(ans);

        // ans=add(4,5,6);
        // System.out.println(ans);

        demo(2,3,4,54,5);
        demo("akhil","varun");
    }

    static void demo(int ...v) {
        System.out.println(Arrays.toString(v));
    }   
    static void demo(String ...v) {
        System.out.println(Arrays.toString(v));
    }   
    

    static int  add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static void fun(int a) {
        System.out.println(a);
    }

    static void fun(String name) {
        System.out.println(name);
    }
}
