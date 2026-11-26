package AlgoTasks.t06_BinarySearch.zadanie62;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLong()) return;
        long n = scanner.nextLong();
        long w = scanner.nextLong();
        long h = scanner.nextLong();

        long left = 1;
        long right = Math.max(n * w, n * h);
        long answer = right;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long cols = mid / w;
            long rows = mid / h;

            if (cols > 0 && rows >= (n + cols - 1) / cols) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(answer);
        scanner.close();
    }
}