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
            HashMap<String, ArrayList<int[]>> map = new HashMap<>();
            int maxR = -1000, minR = 1000, maxC = -1000, minC = 1000;
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                int r = Integer.parseInt(st.nextToken());
                int c = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                int d = "LRDU".indexOf(st.nextToken());
                r *= 2; c *= 2;
                int[] m = new int[]{i+1, r, c, w, d, 1};
                marbles[i] = m; // 번호,r,c,무게,방향,생존
                map.computeIfAbsent(r + " " + c, k -> new ArrayList<>()).add(m);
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
                for (int[] m : marbles) {
                    if (m[5] == 0) continue;

                    int num = m[0], r = m[1], c = m[2], w = m[3], d = m[4];

                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    m[1] = nr;
                    m[2] = nc;

                    if (nr < minR || nc < minC || nr > maxR || nc > maxC) {
                        m[5] = 0;
                        cnt--;
                        continue;
                    }

                    map.computeIfAbsent(nr + " " + nc, k -> new ArrayList<>()).add(m);
                }

                t++;

                for (String k : map.keySet()) {
                    if (map.get(k).size() > 1) {
                        ans = t;
                        ArrayList<int[]> temp = map.get(k);
                        temp.sort((o1, o2) -> o1[3] == o2[3] ? Integer.compare(o2[0], o1[0]) : Integer.compare(o2[3], o1[3]));
                        for (int i = 1; i < temp.size(); i++) {
                            temp.get(i)[5] = 0;
                            cnt--;
                        }
                    }
                }
                
                if (cnt <= 1) break;
                map.clear();
                for (int[] m : marbles) {
                    if (m[5] == 0) continue;

                    int num = m[0], r = m[1], c = m[2], w = m[3], d = m[4];

                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    m[1] = nr;
                    m[2] = nc;

                    if (nr < minR || nc < minC || nr > maxR || nc > maxC) {
                        m[5] = 0;
                        cnt--;
                        continue;
                    }

                    map.computeIfAbsent(nr + " " + nc, k -> new ArrayList<>()).add(m);
                }

                t++;

                for (String k : map.keySet()) {
                    if (map.get(k).size() > 1) {
                        ans = t;
                        ArrayList<int[]> temp = map.get(k);
                        temp.sort((o1, o2) -> o1[3] == o2[3] ? Integer.compare(o2[0], o1[0]) : Integer.compare(o2[3], o1[3]));
                        for (int i = 1; i < temp.size(); i++) {
                            temp.get(i)[5] = 0;
                            cnt--;
                        }
                    }
                }

                int[][] next = new int[cnt][6];
                int nl = 0;
                for (ArrayList<int[]> lst : map.values()) {
                    for (int[] m : lst) {
                        if (m[5] == 1) next[nl++] = m;
                    }
                }

                marbles = next;
            }

            System.out.println(ans == 0 ? -1 : ans);
        }
    }
}