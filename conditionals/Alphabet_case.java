package conditionals;

import java.util.Scanner;

public class Alphabet_case {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);// trim removes the extra spaces and charAt() lets you print whatever at that index (hello --> h)

        System.out.println(ch);

        if (ch >= 'a' && ch <= 'z') { // a -> 97 and z -> 122 {all between are lowercase}
            System.out.println("lowercase");

        } else if((ch >= 'A' && ch <='Z')) {
            System.out.println("Uppercase");// A --> 65 and Z --> 90 {all between are uppercase}
        }
        else{
            System.out.println("Not a valid alphabet");

        in.close();
        }
    }
}
