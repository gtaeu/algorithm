import java.util.*;
import java.io.*;

public class Main {

    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            int n = Integer.parseInt(br.readLine());
            int[][] marbles = new int[n][6];
            HashMap<Integer, int[]> map = new HashMap<>();
            int maxR = -2000, minR = 2000, maxC = -2000, minC = 2000;
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                int r = Integer.parseInt(st.nextToken());
                int c = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                int d = "LRDU".indexOf(st.nextToken());
                r *= 2; c *= 2;
                int[] m = new int[]{i+1, r, c, w, d, 1};
                marbles[i] = m; // 번호,r,c,무게,방향,생존
                maxR = Math.max(maxR, r);
                minR = Math.min(minR, r);
                maxC = Math.max(maxC, c);
                minC = Math.min(minC, c);
            }

            int maxDiff = Math.max(maxR - minR, maxC - minC);
            int t = 0;
            int ans = 0;
            int cnt = n;

            while (maxDiff-- > 0) {
                if (cnt <= 1) break;
                map.clear();
                t++;
                for (int[] m : marbles) {
                    if (m[5] == 0) continue;

                    int num = m[0];
                    int r = m[1];
                    int c = m[2];
                    int w = m[3];
                    int d = m[4];

                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < minR || nc < minC || nr > maxR || nc > maxC) {
                        m[5] = 0;
                        cnt--;
                        continue;
                    }

                    m[1] = nr;
                    m[2] = nc;

                    if (map.containsKey(nr * 10000 + nc)) {
                        ans = t;
                        cnt--;
                        int[] o = map.get(nr * 10000 + nc);
                        int res = getWinner(o, m);
                        if (res == 1) {
                            map.put(nr * 10000 + nc, m);
                            o[5] = 0;
                        }
                        else m[5] = 0;
                    }
                    else {
                        map.put(nr * 10000 + nc, m);
                    }
                }

                int[][] next = new int[cnt][];
                int nl = 0;

                for (int[] m : map.values()) {
                    next[nl++] = m;
                }

                marbles = next;
            }

            System.out.println(ans == 0 ? -1 : ans);
        }
    }

    static int getWinner(int[] o, int[] m) {
        if (m[3] == o[3]) {
            return o[0] > m[0] ? 0 : 1;
        }
        else {
            return o[3] > m[3] ? 0 : 1;
        }
    }
}