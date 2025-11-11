package medium3;

import javax.security.sasl.SaslClient;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите значение переменной М");
        double m = scanner.nextDouble();

        double f0 = 1;
        double f1 = 1;
        double f2 = 2;

        double s = 4;

        while (f2 < m) {
            f0 = f1;
            f1 = f2;
            f2 = f0 + f1;
            s = s + f2;
        }

        s = s + f2;
        s = s - f2;
        System.out.println(s);
    }

}
