
import java.util.Scanner;

public class input {

    public static void main(String[] args) {
        System.out.println("Hey how are you!");
        Scanner input = new Scanner(System.in);//The input variable is a object(created by the scanner class) will read the keyboard input
        // the next->one word, nextline->entire line,int-->only int, float-->only float,boolean-->only take bool are the methods of scanner
        System.out.println(input.nextLine());

        Scanner input1 = new Scanner(System.in);
        System.out.println("Please enter some input:");
        int rollno = input1.nextInt();
        System.out.println("Your roll no is " + rollno);
        //An identifier is the name given to a programming element, such as a variable, method, class or object reference.
        int a = 10;// literal is fixed value(integer,string,floating,boolean) eg -> 10,"Akhil",98.98,true
        int b = 671_872_121;
        System.out.println(b);

        String name = input.nextLine();
        System.out.println(name);

        float marks = input.nextFloat();
        System.out.println(marks);

        input.close();
        input1.close();
    }

}
