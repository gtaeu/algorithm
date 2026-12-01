import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        len = n;
        while(explode());

        StringBuilder sb = new StringBuilder();
        sb.append(len).append('\n');
        for (int a : arr) {
            if (a == 0) break;
            sb.append(a).append('\n');
        }
        System.out.println(sb);
    }

    static int n, m;
    static int[] arr, temp;
    static int len;

    static boolean explode() {
        boolean tof = false;
        int idx = 0;
        temp = new int[n];
        int nl = 0;
        for (int l = 0; l < len;) {
            int r = l;
            while (r < len && arr[l] == arr[r]) r++;

            if (r - l >= m) {
                tof = true;
            }
            else for (int i = l; i < r; i++) temp[idx++] = arr[i];

            l = r;
        }
        arr = temp;
        len = idx;
        return tof;
    }
}