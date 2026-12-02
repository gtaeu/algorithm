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


    // (위에서부터 채워진) 열을 받아서 연속이 2개인 부분을 합친다
    static void compute(int c) {
        int[] next = new int[4];
        int nl = 0;
        int l = 0;

        while (l < 4 && board[l][c] != 0) {
            int r = l;

            while (r < 4 && board[r][c] == board[l][c] && (r - l < 2)) {
                r++;
            }

            if (r-l == 2) {
                next[nl++] = board[l][c] * 2;
            }
            else {
                next[nl++] = board[l][c];
            }

            l = r;
        }

        for (int i = 0; i < 4; i++) board[i][c] = next[i];
    }

    static void build() {
        for (int col = 0; col < 4; col++) {
            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (board[i][col] != 0) board[idx++][col] = board[i][col];
            }
            for (int i = idx; i < 4; i++) board[i][col] = 0;
        }
    }
}