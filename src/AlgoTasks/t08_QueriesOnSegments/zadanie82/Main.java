package AlgoTasks.t08_QueriesOnSegments.zadanie82;

import java.util.Scanner;

public class Main {
    static long[] tree;
    static long[] arr;
    static final long INF = (long) 1e18;

    static void build(int v, int tl, int tr) {
        if (tl == tr) {
            tree[v] = arr[tl];
        } else {
            int tm = (tl + tr) / 2;
            build(2 * v, tl, tm);
            build(2 * v + 1, tm + 1, tr);
            tree[v] = Math.min(tree[2 * v], tree[2 * v + 1]);
        }
    }

    static long query(int v, int tl, int tr, int l, int r) {
        if (l > r) {
            return INF;
        }
        if (l == tl && r == tr) {
            return tree[v];
        }
        int tm = (tl + tr) / 2;
        long leftMin = query(2 * v, tl, tm, l, Math.min(r, tm));
        long rightMin = query(2 * v + 1, tm + 1, tr, Math.max(l, tm + 1), r);
        return Math.min(leftMin, rightMin);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextLong();
        }

        tree = new long[4 * n];
        build(1, 0, n - 1);

        while (scanner.hasNextInt()) {
            int l = scanner.nextInt();
            int r = scanner.nextInt();

            r = r - 1;

            if (r >= n) {
                r = n - 1;
            }
            if (l < 0) {
                l = 0;
            }

            long result = query(1, 0, n - 1, l, r);
            System.out.println(result);
        }

        scanner.close();
    }
}