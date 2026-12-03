import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int j = Integer.parseInt(br.readLine());
        int left = 1;
        int count = 0;
        for (int i = 0; i < j; i++) {
            int now = Integer.parseInt(br.readLine());

            if (now >= left && now <= left + m - 1)
                continue;
            else if (now < left) {
                count += left - now;
                left = now;
            } else {
                count += now - (left + m - 1);
                left = now - m + 1;
            }
        }

        System.out.println(count);
    }
}