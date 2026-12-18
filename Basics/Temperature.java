
import java.util.Scanner;

public class Temperature {

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the temp in C:");
        float in_cen = obj.nextFloat();
        float in_fren = (in_cen * 9 / 5) + 32;
        System.out.println(in_fren);

        obj.close();
    }

}
