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
        // String fruit = in.next();

        // switch (fruit) {
        //     case "mango" -> System.out.println("king of fruits");
        //     case "apple" -> System.out.println("it is a red fruit");
        //     case "orange" -> System.out.println("it has vitamin C");
        //     case "grapes" -> System.out.println("it has sweet taste");
        //     default -> System.out.println("Not in fruit list");
        // }
        int day = in.nextInt();
        System.out.println("Enter 1-7 to get the day: ");
        // switch(day){
        //     case 1 -> System.out.println("Monday");
        //     case 2 -> System.out.println("Tuesday");
        //     case 3 -> System.out.println("Wednesday");
        //     case 4 -> System.out.println("Thursday");
        //     case 5-> System.out.println("Friday");
        //     case 6 -> System.out.println("Saturday");
        //     case 7 -> System.out.println("Sunday");
        // }


        // As there is no break in case 1,2,3,4 it will continue and loop till it finds the break
        // switch (day) {
        //     case 1:
        //     case 2:
        //     case 3:
        //     case 4 :
        //     case 5 :
        //         System.out.println("Weekday");
        //         break;                
        //     case 6:
        //     case 7 :
        //         System.out.println("Weekend");
        //         break;
        // }

        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
        }
    }
}
