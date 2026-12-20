package conditionals;

import java.util.Scanner;

public class SwitchCase {

    /*
        switch(expression)
        //cases
        case(one):
            // do something
            break;
        case(two):
            // do something
            break;
        default:
            // do something

     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String fruit = in.next();

        switch (fruit) {
            case "mango":
                System.out.println("king of fruits");
                break;
            case "apple":
                System.out.println("it is a red fruit");
                break;
            case "orange":
                System.out.println("it has vitamin C");
                break;
            case "grapes":
                System.out.println("it has sweet taste");
                break;
            default:
                System.out.println("Not in fruit list");
                break;
        }
    }
}
