import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];
        temp = new int[n];
        cnt = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        while (explode());

        StringBuilder sb = new StringBuilder();
        sb.append(arr.length - cnt).append('\n');
        for (int i = 0; i < arr.length - cnt; i++) {
            sb.append(arr[i]).append('\n');
        }

        System.out.println(sb);
    }

    static int n, m;
    static int[] arr, temp;
    static int cnt;

    static boolean explode() {
        int l = 0;
        boolean tof = false;
        while (l < arr.length) {
            if (arr[l] == 0) {
                tof = false;
                break;
            }
            int r = l;
            while (r < arr.length && arr[l] == arr[r]) {
                r++;
            }
            
            if (r - l >= m) {
                tof = true;
                for (int i = l; i < r; i++) {
                    arr[i] = 0;
                }
                cnt += r - l;
            }

            l = r;
        }

        int idx = 0;
        Arrays.fill(temp, 0);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                temp[idx++] = arr[i];
            }
        }
        for (int i = 0; i < arr.length; i++) arr[i] = temp[i];

        return tof;
    }
}