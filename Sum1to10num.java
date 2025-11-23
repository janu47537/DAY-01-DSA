public class Sum1to10num {

    static void printNum(int n) {
        if (n > 10) {
            System.out.println("Start!");
            return;
        }

        System.out.println(n);
        printNum(n + 1);
    } 

    public static void main(String[] args) {
        printNum(1);
    }
}
