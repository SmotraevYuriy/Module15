package medium4;

public class Main {
    public static void main(String[] args) {
        if (isPowerOfTwo(128)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

    }

    private static boolean isPowerOfTwo(double n) {
        boolean result;
        if (n == 1) {
            return result =  true;
        } else if (n < 1 || n % 2 != 0) {
            return result = false;
        }
        return isPowerOfTwo(n / 2);

    }

}
