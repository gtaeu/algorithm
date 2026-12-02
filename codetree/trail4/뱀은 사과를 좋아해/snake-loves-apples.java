import java.io.*;
import java.util.*;

public class Main {

    static int n, m, k;
    static int[][] board;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    static int r, c, t;
    static ArrayDeque<int[]> deque;
    static HashSet<Integer> set; 

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        board = new int[n][n];

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            r--; c--;
            board[r][c] = 2; // 0: 빈칸, 1: 뱀, 2: 사과
        }
        board[0][0] = 1;
        r = 0; c = 0;
        t = 0;
        deque = new ArrayDeque<>();
        deque.addLast(new int[]{0, 0});
        set = new HashSet<>();
        set.add(0);
        

        A : for (int p = 0; p < k; p++) {
            st = new StringTokenizer(br.readLine());
            String dir = st.nextToken();
            int q = Integer.parseInt(st.nextToken());
            int d = "UDLR".indexOf(dir);

            while (q-- > 0) {
                // System.out.println(r + " " + c);
                int nr = r + dr[d];
                int nc = c + dc[d];
                if (nr < 0 || nc < 0 || nr >= n || nc >= n) {
                    t++;
                    break A;
                }

                if (board[nr][nc] == 2) {
                    board[nr][nc] = 1;
                    deque.addFirst(new int[]{nr, nc});
                    set.add(nr * n + nc);
                    t++;
                }
                else if (board[nr][nc] == 1) {
                    int[] temp = deque.peekLast();
                    if (temp[0] == nr && temp[1] == nc) {
                        deque.addFirst(deque.pollLast());
                        t++;
                    }
                    else {
                        t++;
                        break A;
                    }
                }
                else {
                    int[] temp = deque.pollLast();
                    set.remove(temp[0] * n + temp[1]);
                    board[temp[0]][temp[1]] = 0;

                    deque.addFirst(new int[]{nr, nc});
                    set.add(nr * n + nc);
                    board[nr][nc] = 1;
                    t++;
                }


                r = nr;
                c = nc;
            }
        }

        System.out.println(t);
    }
}