package AlgoTasks.t08_QueriesOnSegments.zadanie81;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + scanner.nextLong();
        }

        while (scanner.hasNextInt()) {
            int i = scanner.nextInt();
            int j = scanner.nextInt();

            long sum = prefix[j + 1] - prefix[i];
            System.out.println(sum);
        }

        scanner.close();
    }
}