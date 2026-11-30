package AlgoTasks.t07_DynamicProgramming.zadanie71;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n = 0;
        int m = 0;
        int[][] coins = null;

        try (Scanner scanner = new Scanner(new File("roguelike-input.csv"))) {
            java.util.List<String> lines = new java.util.ArrayList<>();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }

            n = lines.size();
            if (n == 0) return;

            m = lines.get(0).split(";").length;

            coins = new int[n][m];
            for (int i = 0; i < n; i++) {
                String[] parts = lines.get(i).split(";");
                for (int j = 0; j < m; j++) {
                    coins[i][j] = Integer.parseInt(parts[j].trim());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден!");
            return;
        }

        int[][] dp = new int[n][m];

        dp[0][0] = coins[0][0];

        for (int j = 1; j < m; j++) {
            dp[0][j] = dp[0][j - 1] + coins[0][j];
        }

        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][0] + coins[i][0];
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = coins[i][j] + Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        int maxCoins = dp[n - 1][m - 1];

        StringBuilder path = new StringBuilder();
        int row = n - 1;
        int col = m - 1;

        while (row > 0 || col > 0) {
            if (row == 0) {
                path.append('R');
                col--;
            } else if (col == 0) {
                path.append('D');
                row--;
            } else {
                if (dp[row][col] == dp[row - 1][col] + coins[row][col]) {
                    path.append('D');
                    row--;
                } else {
                    path.append('R');
                    col--;
                }
            }
        }
        String finalPath = path.reverse().toString();

        try (PrintWriter writer = new PrintWriter("roguelike-output.txt")) {
            writer.println(maxCoins);
            writer.println(finalPath);
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка при записи файла!");
        }
    }
}