import java.util.*;
import java.io.*;

public class Main {

    static int[][] board;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        board = new int[4][4];
        for (int i = 0; i < 4; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 4; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        String str = br.readLine();
        int cnt = "ULDR".indexOf(str);

        for (int i = 0; i < cnt; i++) rotate();
        build();
        compute();
        for (int i = 0; i < 4 - cnt; i++) rotate();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                sb.append(board[i][j]);
                if (j != 3) sb.append(' ');
            }
            if (i != 3) sb.append('\n');
        }

        System.out.println(sb);
    }

    static void rotate() {
        int[][] temp = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                temp[i][j] = board[3 - j][i];
            }
        }
        board = temp;
    }

    static void build() {
        for (int col = 0; col < 4; col++) {
            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (board[i][col] != 0) {
                    board[idx++][col] = board[i][col];
                }
            }
            for (int i = idx; i < 4; i++) board[i][col] = 0;
        }
    }

    static void compute() {
        for (int col = 0; col < 4; col++) {
            int[] temp = new int[4];
            int nl = 0;
            int l = 0;
            int len = getLen(col);

            while (l < len) {
                int r = l;

                while (r < len && board[l][col] == board[r][col] && (r - l < 2)) r++;

                if (r - l == 2) {
                    temp[nl++] = board[l][col] * 2;
                }
                else {
                    temp[nl++] = board[l][col];
                }

                l = r;
            }

            for (int i = 0; i < 4; i++) {
                board[i][col] = temp[i];
            }
        }
    }

    static int getLen(int col) {
        int len = 0;
        for (int i = 0; i < 4; i++) {
            if (board[i][col] != 0) len++;
        }
        return len;
    }
}