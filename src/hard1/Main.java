package hard1;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Пример входных данных
        int[] weights = {1, 5, 3, 3};  // веса предметов
        int[] values = {1, 7, 5, 4};   // стоимости предметов
        int capacity = 7;               // вместимость рюкзака

        // Вычисляем максимальную стоимость
        int maxValue = backpack(weights, values, capacity);

        // Выводим результат
        System.out.println("Максимальная стоимость предметов в рюкзаке: " + maxValue);
    }


    public static int backpack(int[] weights, int[] values, int capacity) {
        int n = weights.length; // количество предметов

        // Создаем таблицу dp размером (n+1) x (capacity+1)
        int[][] dp = new int[n + 1][capacity + 1];

        // Заполняем таблицу
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                // Если текущий предмет не помещается в рюкзак
                if (weights[i - 1] > w) {
                    dp[i][w] = dp[i - 1][w];
                    System.out.println(" ." + i + " " + w);
                } else {
                    // Выбираем максимум между:
                    // 1. Не брать предмет (значение из предыдущей строки)
                    // 2. Взять предмет (стоимость предмета + значение для оставшейся вместимости)
                    dp[i][w] = Math.max(
                            dp[i - 1][w],
                            values[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );
                    System.out.println(i + " " + w);
                }
            }
        }
        System.out.println(Arrays.deepToString(dp));

        // Результат находится в правом нижнем углу таблицы
        return dp[n][capacity];
    }


}


