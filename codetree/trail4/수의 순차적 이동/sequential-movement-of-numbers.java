import java.util.*;
import java.io.*;

public class Main {

    static int n, m;
    static int[][] board;
    static int[] dr = {-1, -1, -1, 0, 1, 1, 1, 0};
    static int[] dc = {-1, 0, 1, 1, 1, 0, -1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        board = new int[n][n];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        while (m-- > 0) {
            A : for (int num = 1; num <= n * n; num++) {
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        if (board[i][j] == num) {
                            change(i, j);
                            continue A;
                        }
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(board[i][j]);
                if (j != n-1) sb.append(' ');
            }
            if (i != n-1) sb.append('\n');
        }

        System.out.println(sb);

    }

    static void change(int r, int c) {
        int maxNum = 0;
        int maxDir = -1;

        for (int d = 0; d < 8; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;
            
            if (board[nr][nc] > maxNum) {
                maxNum = board[nr][nc];
                maxDir = d;
            }
        }

        int tr = r + dr[maxDir];
        int tc = c + dc[maxDir];

        int temp = board[tr][tc];
        board[tr][tc] = board[r][c];
        board[r][c] = temp;
    }
}