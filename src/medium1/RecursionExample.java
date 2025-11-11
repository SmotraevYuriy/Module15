package medium1;

public class RecursionExample {
    public static void main(String[] args) {

        printNumber(5);

    }

    public static void printNumber(int n) {
        if (n < 0) {
            return;
        }
        printNumber(n - 1);

        System.out.println(n);
    }

}
