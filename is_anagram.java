import java.util.*;

public class is_anagram {

    public static boolean checkAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s = sc.nextLine();

        System.out.print("Enter second string: ");
        String t = sc.nextLine();

        boolean result = checkAnagram(s, t);

        if(result)
            System.out.println("Strings are Anagram");
        else
            System.out.println("Strings are NOT Anagram");
    }
}