package conditionals;
public class Main {

    public static void main(String[] args) {
        /*
            syntax of if statements
            if(boolean exp T or F){
            // body
            }
            else {
            //do this
            }
         */
        int salary = 23114;
        if (salary > 10000) {
            salary = salary + 2000;
        } else {
            salary = salary + 1000;
        }
        System.out.println(salary);
    }
}
