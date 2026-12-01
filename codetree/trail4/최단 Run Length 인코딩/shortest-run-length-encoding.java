import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        arr = str.toCharArray();

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int temp = compress();
            ans = Math.min(ans, temp);
            roll();
        }

        System.out.println(ans);
    }

    static char[] arr;

    static int compress() {
        StringBuilder sb = new StringBuilder();
        int l = 0;

        while (l < arr.length) {
            int r = l;
            while (r < arr.length && arr[l] == arr[r]) {
                r++;
            }

            sb.append(arr[l]).append(r-l);
            l = r;
        }
        return sb.length();
    }

    static void roll() {
        char temp = arr[arr.length - 1];
        for (int i = arr.length - 1; i >= 1; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = temp;
    }
}