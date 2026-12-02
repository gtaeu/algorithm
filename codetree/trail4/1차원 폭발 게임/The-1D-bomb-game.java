import java.util.*;
import java.io.*;

public class Main {

    static int n, m, len;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];
        len = n;

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        while(explode());

        StringBuilder sb = new StringBuilder();
        sb.append(len);
        if (len != 0) sb.append('\n');
        for (int i = 0; i < len; i++) {
            sb.append(arr[i]);
            if (i != len-1) sb.append('\n');
        }

        System.out.println(sb);
    }
    
    static boolean explode() {
        int l = 0;
        int[] next = new int[n];
        int nl = 0;
        boolean exploded = false;

        while (l < len) {
            int r = l;

            while (r < len && arr[r] == arr[l]) r++;

            if (r - l >= m) {
                exploded = true;
            }
            else {
                for (int i = l; i < r; i++) {
                    next[nl++] = arr[i];
                }
            }

            l = r;
        }

        if (exploded) {
            len = nl;
            for (int i = 0; i < n; i++) arr[i] = next[i];
        }

        return exploded;
    }
}