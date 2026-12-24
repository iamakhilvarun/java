package functions;

public class PassingExample {
    public static void main(String[] args) {
        String name ="Akhil Varun"; // this name and the name in parameter 'naam' doesnt need to same
        greet(name);
    }

    static void greet(String naam){
        System.out.println(naam);
    }
}
