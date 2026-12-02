import java.util.*;
import java.io.*;

public class Main {

    static int n, m, k;
    static int[][] board;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        while (k-- > 0) {
            explodeAll();
            rotate();
            build();
        }

        explodeAll();

        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] != 0) ans++;
            }
        }

        System.out.println(ans);
    }

    static void explodeAll() {
        for (int c = 0; c < n; c++) {
            while (explode(c));
        }
    }

    static boolean explode(int col) {
        int[] temp = new int[n];
        int[] vals = new int[n];
        int nl = 0;
        int len = 0;
        boolean exploded = false;

        for (int i = 0; i < n; i++) {
            // vals[i] = board[n-1 -i][col];
            // if (board[n-1 - i][col] != 0) len++;
            int v = board[n-1-i][col];
            if (v != 0) vals[len++] = v;
        }

        int l = 0;
        while (l < len) {
            int r = l;
            while (r < len && vals[l] == vals[r]) r++;

            if (r - l >= m) {
                exploded = true;
            }
            else {
                for (int i = l; i < r; i++) {
                    temp[nl++] = vals[i];
                }
            }

            l = r;
        }

        for (int i = 0; i < n; i++) {
            board[n - 1 - i][col] = temp[i];
        }

        return exploded;
    }

    static void rotate() {
        int[][] next = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                next[i][j] = board[n-1 - j][i];
            }
        }
        board = next;
    }

    static void build() {
        for (int col = 0; col < n; col++) {
            int[] vals = new int[n];
            for (int i = 0; i < n; i++) {
                vals[i] = board[n-1-i][col];
            }

            int idx = 0;
            for (int i = 0; i < n; i++) {
                if (vals[i] != 0) vals[idx++] = vals[i];
            }
            for (int i = idx; i < n; i++) {
                vals[i] = 0;
            }

            for (int i = 0; i < n; i++) {
                board[n-1-i][col] = vals[i];
            }
        }
    }
}