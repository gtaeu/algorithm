import java.util.*;
import java.io.*;

public class Main {

    static int n;
    static int[][] board;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());
        board = new int[n][n];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, go(-1, i, 1));
            ans = Math.max(ans, go(i, n, 2));
            ans = Math.max(ans, go(n, i, 0));
            ans = Math.max(ans, go(i, -1, 3));
        }

        System.out.println(ans);
    }

    static int go(int r, int c, int d) {
        r += dr[d];
        c += dc[d];
        int t = 0;

        while (inRange(r, c)) {
            t++;
            int val = board[r][c];
            if (val == 1) {
                d = 3 - d;
            }
            else if (val == 2) {
                if (d == 0 || d == 2) d = 2 - d;
                else d = 4 - d;
            }

            r += dr[d];
            c += dc[d];
        }

        return t+1;
    }

    static boolean inRange(int r, int c) {
        return !(r < 0 || c < 0 || r >= n || c >= n);
    }
}