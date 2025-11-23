import java.util.*;

public class AccessArrayElementsUsingRecursion {

    static void show(int[] a, int i) {
        if (i == a.length) return;
        System.out.println(a[i]);
        show(a, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        show(a, 0);
    }
}
