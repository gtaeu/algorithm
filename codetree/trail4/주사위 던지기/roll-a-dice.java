import java.util.*;
import java.io.*;

public class Main {

    static int n, m, r, c;
    static int[][] board;
    static int top, front, right;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        r--; c--;

        board = new int[n][n];
        top = 1;
        front = 2;
        right = 3;
        st = new StringTokenizer(br.readLine());
        while (m-- > 0) {
            String cur = st.nextToken();
            board[r][c] = 7 - top;
            int d = "UDLR".indexOf(cur);
            int nr = r + dr[d];
            int nc = c + dc[d];
            if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;

            r = nr;
            c = nc;
            change(d);
        }

        board[r][c] = 7 - top;

        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ans += board[i][j];
                // if (board[i][j] != 0) System.out.println(board[i][j]);
            }
        }

        System.out.println(ans);
    }

    static void change(int d) {
        if (d == 0) {
            int temp = top;
            top = front;
            front = 7 - temp;
        }
        else if (d == 1) {
            int temp = front;
            front = top;
            top = 7 - temp;
        }
        else if (d == 2) {
            int temp = top;
            top = right;
            right = 7 - temp;
        }
        else {
            int temp = right;
            right = top;
            top = 7 - temp;
        }
    }
}