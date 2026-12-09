import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int[] count = new int[10];

        for (int i = 0; i < s.length(); i++) {
            int now = s.charAt(i) - '0';
            if (now == 6 || now == 9) {
                if (count[6] == count[9]) count[6]++;
                else count[9]++;
            } else {
                count[now]++;
            }
        }

        int max = count[0];
        for (int i = 0; i <= 9; i++)
            if (max < count[i]) max = count[i];

        System.out.println(max);
    }
}