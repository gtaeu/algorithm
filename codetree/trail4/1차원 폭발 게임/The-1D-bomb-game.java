import java.util.*;
import java.io.*;

public class Main {

    static int n, m;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        while (explode());

        StringBuilder sb = new StringBuilder();
        sb.append(getLen());

        if (getLen() != 0) {
            sb.append('\n');
            for (int i = 0; i < getLen(); i++) {
                sb.append(arr[i]).append('\n');
            }
        }

        System.out.println(sb);
    }

    static boolean explode() {
        int len = getLen();
        int l = 0;
        boolean exploded = false;
        int[] temp = new int[n];
        int nl = 0;

        while (l < len) {
            int r = l;
            while (r < len && arr[l] == arr[r]) r++;

            if (r - l >= m) {
                exploded = true;
            }
            else {
                for (int i = l; i < r; i++) {
                    temp[nl++] = arr[i];
                }
            }

            l = r;
        }
        arr = temp;

        return exploded;
    }

    static int getLen() {
        int len = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                len++;
            }
        }
        return len;
    }
}