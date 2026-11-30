package AlgoTasks.t07_DynamicProgramming.zadanie73;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String s1 = "";
        String s2 = "";

        try (Scanner scanner = new Scanner(new File("lcs-input.txt"))) {
            if (scanner.hasNextLine()) {
                s1 = scanner.nextLine().trim();
            }
            if (scanner.hasNextLine()) {
                s2 = scanner.nextLine().trim();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден!");
            return;
        }

        int n = s1.length();
        int m = s2.length();

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        System.out.println(dp[n][m]);
    }
}