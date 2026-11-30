package AlgoTasks.t07_DynamicProgramming.zadanie72;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n = 0;
        int[] arr = null;

        try (Scanner scanner = new Scanner(new File("lis-input.txt"))) {
            if (!scanner.hasNextInt()) return;
            n = scanner.nextInt();
            arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден!");
            return;
        }

        int[] dp = new int[n];
        int[] prev = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            prev[i] = -1;
        }

        int maxLength = 1;
        int lastIndex = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                lastIndex = i;
            }
        }

        List<Integer> result = new ArrayList<>();
        int current = lastIndex;
        while (current != -1) {
            result.add(arr[current]);
            current = prev[current];
        }

        try (PrintWriter writer = new PrintWriter("lis-output.txt")) {
            writer.println(maxLength);
            for (int i = result.size() - 1; i >= 0; i--) {
                writer.print(result.get(i));
                if (i > 0) {
                    writer.print(" ");
                }
            }
            writer.println();
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка при записи файла!");
        }
    }
}