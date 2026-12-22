package conditionals;

import java.util.Scanner;

public class nested_loops {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
    
        int empID = in.nextInt();
        String Department = in.next();

        switch (empID) {
            case 1:
                System.out.println("Akhil kumar Varun");
                break;
            case 2:
                System.out.println("Rahul singh");
                break;
            case 3:
                System.out.println("Emp number 3");
                switch (Department) {
                    case "IT":
                        System.out.println("IT deparment");
                        break;
                    case "Mangement":
                        System.out.println("Mangement deparment");
                        break;
                    
                    default:
                        System.out.println("No department entered");
                        break;
                }
            default:
                System.out.println("Enter correct EmpID");
                break;
        }
    }
}
