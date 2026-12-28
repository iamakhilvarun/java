package Linear_search;
import java.util.Arrays;

public class StringInString {

    public static void main(String[] args) {
        String name = "Akhil";
        char target = 'h';
        // System.out.println(search(name, target));

        System.out.println(Arrays.toString(name.toCharArray())); // converts the string into the array
        System.out.println(search2(name, target)); // then find the target and return true/false    
    }

    static boolean search2(String str, char target) {
        if (str.length() == 0) {
            return false;
        }
        for (char ch : str.toCharArray()) {
            if (ch == target) {
                return true;
            }
        }
        return false;
    }

    static boolean search(String str, char target) {
        if (str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (target == str.charAt(i)) {
                return true;
            }
        }
        return false;
    }
}
