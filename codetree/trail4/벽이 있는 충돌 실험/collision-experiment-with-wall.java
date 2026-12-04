import java.util.*;
import java.io.*;

public class Main {

    static int t, n, m;
    static int[][][] board, copy;
    static int[][] marbles;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static int[] changeDir = {1, 0, 3, 2};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        String direction = "UDLR";

        t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());
            board = new int[n][n][2];
            copy = new int[n][n][2];
            int[][] marbles = new int[m][3];
            int idx = 0;

            while (m-- > 0) {
                st = new StringTokenizer(br.readLine());
                int r = Integer.parseInt(st.nextToken());
                int c = Integer.parseInt(st.nextToken());
                r--; c--;
                int d = "UDLR".indexOf(st.nextToken());
                board[r][c] = new int[]{1, d};
                marbles[idx++] = new int[]{r, c, d};
            }

            int count = n * 2;
            while (count-- > 0) {
                // StringBuilder sb = new StringBuilder();
                // for (int[][] rows : board) {
                //     for (int[] row : rows) {
                //         sb.append(Arrays.toString(row));
                //         sb.append(' ');
                //     }
                //     sb.append('\n');
                // }
                // System.out.println(sb);
                
                for (int[][] rows : copy) {
                    for (int[] row : rows) Arrays.fill(row, 0);
                }
                for (int i = 0; i < idx; i++) {
                    int[] m = marbles[i];
                    int r = m[0];
                    int c = m[1];
                    int d = board[r][c][1];
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                        if (copy[r][c][0] >= 1) copy[r][c][0]++;
                        else {
                            copy[r][c] = new int[]{1, changeDir[d]};
                        }
                    }
                    else {
                        if (copy[nr][nc][0] >= 1) copy[nr][nc][0]++;
                        else copy[nr][nc] = new int[]{1, d};
                    }
                }

                // sb = new StringBuilder();
                // for (int[][] rows : copy) {
                //     for (int[] row : rows) {
                //         sb.append(Arrays.toString(row));
                //         sb.append(' ');
                //     }
                //     sb.append('\n');
                // }
                // System.out.println(sb);
                // System.out.println("---");


                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        if (copy[i][j][0] >= 2) copy[i][j][0] = 0;
                    }
                }

                idx = 0;
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < n; j++) {
                        board[i][j][0] = copy[i][j][0];
                        board[i][j][1] = copy[i][j][1];
                        if (copy[i][j][0] == 1) {
                            marbles[idx++] = new int[]{i, j, copy[i][j][1]};
                        }
                    }
                }
            }

            System.out.println(idx);
        }
    }
}