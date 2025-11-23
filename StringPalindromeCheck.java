import java.util.*;

public class StringPalindromeCheck {

    static boolean check(String s, int i) {
        int j = s.length() - 1 - i;
        if (i >= j) return true;
        if (s.charAt(i) != s.charAt(j)) return false;
        return check(s, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        if (check(s, 0))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
