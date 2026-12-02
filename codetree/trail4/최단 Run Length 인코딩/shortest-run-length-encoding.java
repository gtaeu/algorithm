import java.util.*;
import java.io.*;

public class Main {

    static char[] arr;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        arr = br.readLine().toCharArray();

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            ans = Math.min(ans, build());
            rotate();
        }

        System.out.println(ans);
    }
    
    static void rotate() {
        char temp = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
    }

    static int build() {
        StringBuilder sb = new StringBuilder();

        int l = 0;
        while (l < arr.length) {
            int r = l;

            while (r < arr.length && arr[l] == arr[r]) {
                r++;
            }

            sb.append(r - l);
            sb.append(arr[l]);
            l = r;
        }

        return sb.length();
    }
}