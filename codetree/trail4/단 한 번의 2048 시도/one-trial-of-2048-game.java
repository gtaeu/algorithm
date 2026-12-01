import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        board = new int[4][4];
        
        for (int i = 0; i < 4; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 4; j++){
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        String str = br.readLine();
        HashMap<String, Integer> map = new HashMap<>();
        map.put("U", 0);
        map.put("D", 2);
        map.put("L", 1);
        map.put("R", 3);

        for (int i = 0; i < map.get(str); i++) rotate();
        build();
        for (int i = 0; i < 4 - map.get(str); i++) rotate();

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

    static int[][] board, next;

    static void rotate() {
        next = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                next[i][j] = board[3 - j][i];
            }
        }
        board = next;
    }

    static void build() {
        int[] next;
        for (int c = 0; c < 4; c++) {
            next = new int[4];
            int nl = 0;
            for (int l = 0; l < 4;) {
                int r = l;
                if (board[r][c] == 0) {
                    l++;
                    continue;
                }

                while (r < 4 && board[r][c] == board[l][c] && (r - l < 2)) {
                    r++;
                }

                if (r - l == 2) {
                    next[nl++] = board[l][c] * 2;
                    l = r;
                }
                else {
                    next[nl++] = board[l][c];
                    l = r;
                }
            }
            for (int i = 0; i < 4; i++) board[i][c] = next[i];
        }
    }
}