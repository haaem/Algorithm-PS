import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        int n = Integer.parseInt(br.readLine());
        int[] A = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++)
            A[i] = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(br.readLine());
        int[] B = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++)
            B[i] = Integer.parseInt(st.nextToken());

        int aSize = n * (n + 1) / 2;
        int bSize = m * (m + 1) / 2;
        long[] aSum = new long[aSize];
        long[] bSum = new long[bSize];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += A[j];
                aSum[idx++] = sum;
            }
        }
        
        idx = 0;
        for (int i = 0; i < m; i++) {
            int sum = 0;
            for (int j = i; j < m; j++) {
                sum += B[j];
                bSum[idx++] = sum;
            }
        }

        Arrays.sort(aSum);
        Arrays.sort(bSum);

        long count = 0;
        int left = 0, right = bSize - 1;

        while (left < aSize && right >= 0) {
            long sum = aSum[left] + bSum[right];

            if (sum == T) {
                long va = aSum[left];
                long vb = bSum[right];

                long ca = 0, cb = 0;

                while (left < aSize && aSum[left] == va) {
                    left++;
                    ca++;
                }

                while (right >= 0 && bSum[right] == vb) {
                    right--;
                    cb++;
                }

                count += ca * cb;
            } else if (sum < T)
                left++;
            else
                right--;
        }

        System.out.println(count);
    }
}
