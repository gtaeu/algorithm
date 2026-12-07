import java.util.*;
import java.io.*;


public class Main {

    static int n, r, c;
    static char[][] board;
    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int[][][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        r--; c--;
        visited = new int[n][n][4];

        board = new char[n][n];
        for (int i = 0; i < n; i++) {
            String temp = br.readLine();
            for (int j = 0; j < n; j++) {
                board[i][j] = temp.charAt(j);
            }
        }

        int t = 0;
        int d = 1;
        while (inRange(r, c)) {

            if (visited[r][c][d] == 1) {
                System.out.println(-1);
                System.exit(0);
            }

            visited[r][c][d] = 1;
            
            int nr = r + dr[d];
            int nc = c + dc[d];

            if (!inRange(nr, nc)) {
                t++;
                break;
            }

            if (board[nr][nc] == '#') {
                d = (d + 4 - 1) % 4;
                continue;
            }
            
            int nnr = nr + dr[(d+1)%4];
            int nnc = nc + dc[(d+1)%4];
            if (board[nnr][nnc] == '#') {
                t++;
                r = nr;
                c = nc;
            }
            else {
                r = nnr;
                c = nnc;
                t += 2;
                d = (d+1) % 4;
            }
        }
        System.out.println(t);
        
    }

    static boolean inRange(int r, int c) {
        return !(r < 0 || c < 0 || r >= n || c >= n);
    }

}