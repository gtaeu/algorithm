import java.util.*;
import java.io.*;

public class Main {

    static int n, m, t;
    static int[][] board, locs, copy;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        t = Integer.parseInt(st.nextToken());

        board = new int[n][n];
        copy = new int[n][n];
        locs = new int[n][n];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            r--; c--;

            locs[r][c] = 1;
        }

        while (t-- > 0) {
            for (int[] row : copy) Arrays.fill(row, 0);

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (locs[i][j] == 1) {
                        int r = i;
                        int c = j;
                        int maxNum = 0;
                        int maxDir = -1;
                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;

                            if (maxNum < board[nr][nc]) {
                                maxNum = board[nr][nc];
                                maxDir = d;
                            }
                        }

                        r += dr[maxDir];
                        c += dc[maxDir];
                        copy[r][c] += 1;
                    }
                }
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (copy[i][j] > 1) copy[i][j] = 0;
                }
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) locs[i][j] = copy[i][j];
            }
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (locs[i][j] == 1) ans++;
            }
        }

        System.out.println(ans);
    }

}