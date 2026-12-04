import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long n = Long.parseLong(st.nextToken());
        long m = Long.parseLong(st.nextToken());

        if (n == 1)
            System.out.println(1);
        else if (n == 2)
            System.out.println(Math.min(3, (m - 1) / 2) + 1);
        else if (m < 7)
            System.out.println(Math.min(3, m - 1) + 1);
        else
            System.out.println(m - 2);
    }
}