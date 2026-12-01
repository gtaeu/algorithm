import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[][] board = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int[][] lookup = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] <= 0) continue;
                int r = j;
                while (r < m && board[i][r] > 0) r++;
                lookup[i][j] = r - j;
            }
        }

        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] <= 0) continue;
                int minRight = lookup[i][j];
                int len = 1;
                ans = Math.max(ans, len * minRight);
                while (i + len < n && board[i+len][j] > 0) {
                    minRight = Math.min(minRight, lookup[i + len][j]);
                    len++;
                    ans = Math.max(ans, len * minRight);
                }
            }
        }

        System.out.println(ans == Integer.MIN_VALUE ? -1 : ans);
    }
}