package AlgoTasks.t06_BinarySearch.zadanie61;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int m = scanner.nextInt();
        int[] queries = new int[m];
        for (int i = 0; i < m; i++) {
            queries[i] = scanner.nextInt();
        }

        for (int i = 0; i < m; i++) {
            int target = queries[i];
            int closest = findClosest(arr, target);
            System.out.print(closest);
            if (i < m - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        scanner.close();
    }

    private static int findClosest(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        if (left == 0) {
            return arr[0];
        }

        int diffRight = Math.abs(arr[left] - target);
        int diffLeft = Math.abs(arr[left - 1] - target);

        if (diffLeft <= diffRight) {
            return arr[left - 1];
        } else {
            return arr[left];
        }
    }
}