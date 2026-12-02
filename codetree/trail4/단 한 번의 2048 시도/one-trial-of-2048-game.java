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
        String dir = "ULDR";
        int d = "ULDR".indexOf(str);

        for (int i = 0; i < d; i++) rotate();
        build();
        for (int c = 0; c < 4; c++) compute(c);
        build();
        for (int i = 0; i < 4 - d; i++) rotate();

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
        int[][] next = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                next[i][j] = board[3-j][i];
            }
        }
        board = next;
    }

    static void compute(int col) {
        int l = 0;
        int idx = 0;
        while (l < 4) {
            if (board[l][col] == 0) break;

            int r = l;
            while (r - l < 2 && r < 4 && board[l][col] == board[r][col]) {
                r++;
            }

            if (r - l == 2) {
                board[idx++][col] = board[l][col] * 2;
                board[r-1][col] = 0;
            }
            else {
                board[idx++][col] = board[l][col];
            }

            l = r;
        }
        for (int i = idx; idx < 4; idx++) board[idx][col] = 0;
    }

    static void build() {
        for (int col = 0; col < 4; col++) {
            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (board[i][col] != 0) board[idx++][col] = board[i][col];
            }
            for (int i = idx; i < 4; i++) {
                board[i][col] = 0;
            }
        }
    }
}