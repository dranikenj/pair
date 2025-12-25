import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int size = 1000;
        int[] data = new int[size];
        Random rnd = new Random();

        int minValue = Integer.MAX_VALUE;

        for (int i = 0; i < size; i++) {
            data[i] = rnd.nextInt(1, 10000);
            if (data[i] < minValue) {
                minValue = data[i];
            }
        }

        int pairCount = 0;
        int bestSum = 0;

        for (int i = 0; i < size - 1; i++) {
            if (data[i] % 16 == minValue || data[i + 1] % 16 == minValue) {
                pairCount++;
                int sum = data[i] + data[i + 1];
                if (sum > bestSum) {
                    bestSum = sum;
                }
            }
        }

        System.out.println("Найдено пар: " + pairCount);
        System.out.println("Максимальная сумма: " + bestSum);
    }
}
