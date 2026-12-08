import java.util.*;
import java.io.*;

public class Main {

    static int[][] board, copy;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        board = new int[4001][4001];
        copy = new int[4001][4001];
        while (T-- > 0) {
            int n = Integer.parseInt(br.readLine());
            int[][] marbles = new int[n][];
            int len = n;

            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                int r = Integer.parseInt(st.nextToken());
                int c = Integer.parseInt(st.nextToken());
                r += 1000; c += 1000;
                r *= 2; c *= 2;
                int w = Integer.parseInt(st.nextToken());
                int d = "LRDU".indexOf(st.nextToken());

                marbles[i] = new int[]{i+1, r, c, w, d, 1};
                board[r][c] = 1;
            }

            int cnt = 4000;
            int ans = 0;
            int t = 0;
            while (len > 1 && cnt-- > 0) {
                t++;
                HashSet<Integer> set = new HashSet<>();
                for (int[] m : marbles) {
                    if (m[5] == 0) continue;

                    int num = m[0];
                    int r = m[1];
                    int c = m[2];
                    int w = m[3];
                    int d = m[4];

                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    m[1] = nr;
                    m[2] = nc;
                    if (m[1] < 0 || m[2] < 0 || m[1] > 4000 || m[2] > 4000) {
                        m[5] = 0;
                        len--;
                        continue;
                    }

                    copy[m[1]][m[2]]++;
                    if (copy[m[1]][m[2]] > 1) {
                        set.add(m[1] * 10000 + m[2]);
                    }
                }

                for (int loc : set) {
                    int[] o = null;

                    for (int[] m : marbles) {
                        if (m[5] == 0) continue;

                        if (m[1]*10000 + m[2] == loc) {
                            if (o == null) {
                                o = m;
                            }
                            else {
                                len--;
                                ans = t;
                                if (getWinner(o, m) == 1) {
                                    o[5] = 0;
                                    o = m;
                                }
                                else {
                                    m[5] = 0;
                                }
                            }
                        }
                    }
                }
                int[][] temp = new int[len][];
                    int idx = 0;

                    for (int[] m : marbles) {
                        if (m[5] == 1) {
                            temp[idx++] = m;
                            copy[m[1]][m[2]] = 0;
                        }
                        else {
                            if (!(m[1] < 0 || m[2] < 0 || m[1] > 4000 || m[2] > 4000)) {
                                copy[m[1]][m[2]] = 0;
                            }
                        }
                    }

                marbles = temp;
            }

            System.out.println(ans == 0 ? -1 : ans);
        }
    }

    static int getWinner(int[] o, int[] m) {
        if (o[3] == m[3]) {
            return m[0] > o[0] ? 1 : 0;
        }
        else {
            return m[3] > o[3] ? 1 : 0;
        }
    }
}