import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<Integer>[][] board;
    static int n, m;
    static int[] dr = {-1, -1, 0, 1, 1, 1, 0, -1};
    static int[] dc = {0, 1, 1, 1, 0, -1, -1, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        board = new ArrayList[n][n];

        for (ArrayList[] row : board) {
            for (int i = 0; i < n; i++) {
                row[i] = new ArrayList<>();
            }
        }

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                board[i][j].add(Integer.parseInt(st.nextToken()));
            }
        }

        st = new StringTokenizer(br.readLine());
        while (m-- > 0) {

            int a = Integer.parseInt(st.nextToken());
            int[] loc = find(a);
            int r = loc[0];
            int c = loc[1];
            int k = loc[2];

            int[] maxLoc = getMaxLoc(r, c, a);
            if (maxLoc == null) continue;

            board[maxLoc[0]][maxLoc[1]].addAll(board[r][c].subList(k, board[r][c].size()));

            board[r][c] = new ArrayList<>(board[r][c].subList(0, k));
        }


        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j].size() == 0) {
                    sb.append("None");
                    sb.append('\n');
                }
                else {
                    for (int k = board[i][j].size() - 1; k >= 0; k--) {
                        sb.append(board[i][j].get(k));
                        sb.append(' ');
                    }
                    sb.append('\n');
                }
            }
        }

        System.out.println(sb);

    }

    static int[] find(int a) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < board[i][j].size(); k++) {
                    if (a == board[i][j].get(k)) {
                        return new int[]{i, j, k};
                    }
                }
            }
        }

        return null;
    }

    static int[] getMaxLoc(int r, int c, int a) {
        int ret = -1;
        int[] res = new int[2];

        for (int d = 0; d < 8; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];
            if (nr < 0 || nc < 0 || nr >= n || nc >= n) continue;

            if (board[nr][nc].size() != 0 && Collections.max(board[nr][nc]) > ret) {
                ret = Collections.max(board[nr][nc]);
                res[0] = nr;
                res[1] = nc;
            }
        }

        return ret == -1 ? null : res;
    }
}