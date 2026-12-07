import java.util.*;
import java.io.*;

public class Main {

    static int n, m, t, k;
    static int[][] board, copy;
    static int[][] marbles;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static int[] changeDir = {1, 0, 3, 2};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        t = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        board = new int[n][n];
        copy = new int[n][n];
        marbles = new int[m][]; // [번호, r, c, 속력, 방향, 파괴여부(0이면 파괴)]

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            r--; c--;
            int d = "UDLR".indexOf(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            marbles[i] = new int[]{i+1, r, c, v, d, 1};
            board[r][c] += 1;
        }

        while (t-- > 0) {
            for (int[] row : copy) Arrays.fill(row, 0);

            for (int[] m : marbles) {
                if (m[5] == 0) continue;

                int num = m[0];
                int r = m[1];
                int c = m[2];
                int v = m[3];
                int d = m[4];

                for (int i = 0; i < v; i++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                        d = changeDir[d];
                        nr = r + dr[d];
                        nc = c + dc[d];
                    }
                    r = nr;
                    c = nc;
                }

                m[1] = r;
                m[2] = c;
                m[4] = d;
                copy[r][c] += 1;
            }

            build();

        }

        int ans = 0;
        for (int[] m : marbles) {
            if (m[5] == 1) ans++;
        }

        System.out.println(ans);
        
    }

    static void build() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (copy[i][j] > k) {
                    List<int[]> temp = new ArrayList<>();
                    for (int[] m : marbles) {
                        if (m[5] == 0) continue;
                        if (m[1] == i && m[2] == j) {
                            temp.add(m);
                        }
                    }
                    temp.sort((o1, o2) -> o1[3] == o2[3] ? Integer.compare(o2[0], o1[0]) : Integer.compare(o2[3], o1[3]));
                    int idx = temp.size()-1;
                    while (copy[i][j] > k) {
                        temp.get(idx--)[5] = 0;
                        copy[i][j]--;
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = copy[i][j];
            }
        }
    }
}