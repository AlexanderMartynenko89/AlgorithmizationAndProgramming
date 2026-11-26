package AlgoTasks.t06_BinarySearch.zadanie63;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNext()) {
            return;
        }

        String input = scanner.next();
        double a = Double.parseDouble(input);
        double left = 0.0;
        double right = 1e6;

        for (int i = 0; i < 100; i++) {
            double mid = left + (right - left) / 2;
            double value = mid * mid - mid + Math.sqrt(mid);

            if (value < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        System.out.printf("%.6f%n", left);

        scanner.close();
    }
}