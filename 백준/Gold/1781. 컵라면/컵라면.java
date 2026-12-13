import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        PriorityQueue<Problem> pq = new PriorityQueue<>((p1, p2) -> p1.date - p2.date);

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            pq.offer(new Problem(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }

        PriorityQueue<Problem> minPq = new PriorityQueue<>((p1, p2) -> p1.num - p2.num);
        while (!pq.isEmpty()) {
            Problem p = pq.poll();
            minPq.offer(p);

            if (minPq.size() > p.date) minPq.poll();
        }

        int sum = 0;
        while (!minPq.isEmpty()) sum += minPq.poll().num;

        System.out.println(sum);
    }

    private static class Problem {
        int date, num;

        Problem(int date, int num) {
            this.date = date;
            this.num = num;
        }
    }
}
