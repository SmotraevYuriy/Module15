package medium2;

public class Main {
    public static void main(String[] args) {

        int result = get(9);
        System.out.println(result);
    }

    public static int get(int n) {
        if (n == 0 || n == 1) {
            return 0;
        }
        if (n == 2) {
            return 1;
        }
        int[] result = new int[n];
        result[0] = 0;
        result[1] = 0;
        result[2] = 1;
        for (int i = 3; i < result.length; i++) {
            result[i] = result[i - 1] + result[i - 2] + result[i - 3];
        }
        return result[n - 1];
    }
}
