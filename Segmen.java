
import java.util.*;

public class Segmen {

    static int[] tree;

 
    static void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, 2 * node, start, mid);
        build(arr, 2 * node + 1, mid + 1, end);

        tree[node] = Math.min(
            tree[2 * node],
            tree[2 * node + 1]
        );
    }

    // Range minimum query
    static int query(int node, int start, int end, int l, int r) {

        // No overlap
        if (r < start || end < l) {
            return Integer.MAX_VALUE;
        }

        // Complete overlap
        if (l <= start && end <= r) {
            return tree[node];
        }

        // Partial overlap
        int mid = (start + end) / 2;

        int left = query(2 * node, start, mid, l, r);
        int right = query(2 * node + 1, mid + 1, end, l, r);

        return Math.min(left, right);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        tree = new int[4 * n];

        build(arr, 1, 0, n - 1);

        while (q-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            System.out.println(
                query(1, 0, n - 1, a - 1, b - 1)
            );
        }

        sc.close();
    }
}
