import java.util.*;

public class ProductOfnNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Product = " + prod(num));
    }

    public static int prod(int num) {
        if (num == 1) {
            return 1;
        } else {
            return num * prod(num - 1);
        }
    }
}
 
    

