import java.io.*;
import java.util.*;

public class Main {
    static int n, m, max, sum;
    static int[] arr;
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
            max = Math.max(arr[i], max);
            sum += arr[i];
        }

        int left = max;
        int right = sum;
        int res = 0;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (getCount(mid) <= m) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(res);
    }

    static int getCount(int K) {
        int count = 1;
        int money = K;

        for (int i : arr) {
            if (money < i) {
                count++;
                money = K - i;
            } else {
                money -= i;
            }
        }

        return count;
    }
}