package Array;

// An array is a way to store multiple values of some data type inside a single variable


public class Main {
    //syntax
    //datatype[] variable_name = new datatype[size];
    public static void main(String[] args) {
        // Q: Store 5 roll no.
        // int rno1 = 1;
        // int rno2 = 2;
        // int rno3 = 3;
        // int rno4 = 4;
        // int rno5 = 5;
        
        // // Q: Store 5 roll no.
        // int[] rnos = new int[5];
        // // or you can directly write
        // int[] rnos2 = {11,21,32,43,34};

        int[] rnos; // declaretion of array .ros is getting defined in the stack
        rnos = new int[5]; // intialisation the memory allocation-->(new)


        System.out.println(rnos[1]);

        String[] arr= new String[4];
        System.out.println(arr[0]);

    }   
}
