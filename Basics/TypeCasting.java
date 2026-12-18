// Typecasting means converting a value from one data type to another data type

public class TypeCasting {

    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        // float num = input.nextFloat();
        // System.out.println(num);

        // // Typecasting
        // int a = (int) (787.12f);
        // System.out.println(a);
        // automatic type promotion in expressions
        int c = 321;// int takes 4 bytes of storage(34 bit)
        byte b = (byte) c;// byte takes 1 byte of storage(8 bit)
        // byte can store values between : -128 to 127
        System.out.println(b);

        int x = 257;
        byte z = (byte) (x);

        System.out.println(z);

        byte q = 20;
        byte r = 20;
        byte p = 2;
        int o = (q * r) / p;
        System.out.println(o);

        // byte j = 50;
        // j = j * 2; // need to do typecasting
        int num = 'A';
        System.out.println(num);// prints the ascii number assigned to that letter

        System.out.println(3 * 3.0973f);// will give the float(promotes the answer to float)

        byte ad = 42;
        char ch = 'a';
        short s = 1024;
        int i = 5000;
        float dec = 5.67f;
        double dou = 0.1234;
        double result = (dec * ad) + (i / ch) - (dou - s);
        System.out.println(result);
        System.out.println((dec * ad) + " " + (i / ch) + " " + (dou - s));
    }
}
