import java.util.*;

public class EvenOrOddUsingRecursion{

    static String check(int n) {
        if (n == 0) return "Even";
        if (n == 1) return "Odd";
        return check(n - 2);
    }

    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        System.out.println(check(n));
    }
}
 