import java.util.*;

public class is_subsequence {

    public static boolean checkSubsequence(String s, String t) {

        int i = 0, j = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == s.length();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string (s): ");
        String s = sc.nextLine();

        System.out.print("Enter second string (t): ");
        String t = sc.nextLine();

        boolean result = checkSubsequence(s, t);

        if(result)
            System.out.println("s is a subsequence of t");
        else
            System.out.println("s is NOT a subsequence of t");
    }
}