package functions;

public class Scope {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // ============ Block scope ==============
        {
            //  int a = 78; // here we cannot initalise the 'a' again as it is already in main function 
            a = 100; // we can reassign the original ref variable to other value

            int c = 69;
            // values which is intitalised in this block will remain in the block
        }
        // System.out.println(c);// outside the block scope cannot access

        // scoping in the for loop
        for (int i = 0; i < 4; i++) {
            System.out.println(i);
        }
        // System.out.println(i); // 'i' can only be acessed by the for loop block

    }

    // =============== Function scope ===============
    static void random() {
        // System.out.println(a); //we can't access a in another function
        int a = 67; // function scope (can be used function)
        System.out.println(a);
    }

    static void swap(int num1, int num2) {
        int temp = num1;
        num1 = num2;
        num2 = temp;

        // this change will only be valid in this function scope only
    }

}
