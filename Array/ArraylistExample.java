package Array;

// Array list is used when we want to dynamically allocate memory to the array(not fixed size ,we use size how much we need only)

import java.util.ArrayList;
import java.util.Scanner;

public class ArraylistExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Syntax
        ArrayList<Integer> list = new ArrayList<>(10);

        // list.add(12);
        // list.add(34);
        // list.add(16);
        // list.add(15);
        // list.add(90);
        // list.add(110);
        // list.add(167);

        // System.out.println(list.contains(90));// returns bool

        // System.out.println(list);
        // list.set(0,99);// we use set to update the list
        // list.remove(2);
        // System.out.println(list);

        //input
        for (int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }
        System.out.println("\n");
        //get item at any index
        for (int i = 0; i < 5; i++) {
            System.out.print(list.get(i)+" ");// pass index here, list[index] syntax will not work here
        }
    }
}
