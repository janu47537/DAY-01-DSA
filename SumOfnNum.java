import java.util.*;

public class SumOfnNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Sum = " + add(num));
    }

    public static int add(int num) {
        if (num == 0) {
            return 0;
        } else {
            return num + add(num - 1);
        }
    }
}
