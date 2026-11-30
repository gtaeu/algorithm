import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        ans = 0;
        exp = 1;
        board = new int[n][n];
        read = new int[n][n];
        r--; c--;
        read[r][c] = 1;
        board[r][c] = 1;
        

        while (m-- > 0) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (read[i][j] == 1) {
                        spread(i, j);
                    }
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    read[i][j] = board[i][j];
                }
            }
            exp *= 2;
        }

        for (int i = 0; i < n; i++) {
            // System.out.println(Arrays.toString(board[i]));
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 1) ans++;
            }
        }

        

        System.out.println(ans);
    }

    static int n, m, r, c, ans;
    static int[][] board, read;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static int exp;

    static void spread(int r, int c) {
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i] * exp;
            int nc = c + dc[i] * exp;
            if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;
            board[nr][nc] = 1;
        }
    }
}