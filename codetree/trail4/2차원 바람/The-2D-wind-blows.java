import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        q = Integer.parseInt(st.nextToken());
        board = new int[n][m];
        copy = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                int temp = Integer.parseInt(st.nextToken());
                board[i][j] = temp;
                copy[i][j] = temp;
            }
        }

        while (q-- > 0) {
            st = new StringTokenizer(br.readLine());
            int sr = Integer.parseInt(st.nextToken());
            int sc = Integer.parseInt(st.nextToken());
            int er = Integer.parseInt(st.nextToken());
            int ec = Integer.parseInt(st.nextToken());
            sr--; sc--; er--; ec--;

            rotate(sr, sc, er, ec);
            compute(sr, sc, er, ec);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sb.append(board[i][j]);
                if (j != m-1) sb.append(' ');
            }
            if (i != n-1) sb.append('\n');
        }

        System.out.println(sb);
    }

    static int n, m, q;
    static int[][] board, copy;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    static void rotate(int sr, int sc, int er, int ec) {
        int temp = board[sr][sc];
        for (int r = sr; r < er; r++) board[r][sc] = board[r+1][sc];
        for (int c = sc; c < ec; c++) board[er][c] = board[er][c+1];
        for (int r = er; r > sr; r--) board[r][ec] = board[r-1][ec];
        for (int c = ec; c > sc; c--) board[sr][c] = board[sr][c-1];
        board[sr][sc+1] = temp;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                copy[i][j] = board[i][j];
    }

    static void compute(int sr, int sc, int er, int ec) {
        for (int i = sr; i <= er; i++) {
            for (int j = sc; j <= ec; j++) {
                int sum = board[i][j];
                int cnt = 1;
                for (int d = 0; d < 4; d++) {
                    int nr = i + dr[d];
                    int nc = j + dc[d];
                    if (nr < 0 || nc < 0 || nr >= n || nc >= m) continue;

                    sum += board[nr][nc];
                    cnt++;
                }
                copy[i][j] = sum / cnt;
            }
        }
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                board[i][j] = copy[i][j];
    }
}