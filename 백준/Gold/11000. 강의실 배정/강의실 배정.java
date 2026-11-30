import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());

		StringTokenizer st;

		int[][] time = new int[n][2];

		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			time[i] = new int[] { Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()) };
		}

		Arrays.sort(time, (o1, o2) -> o1[0] - o2[0]);

		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.offer(time[0][1]);

		for (int i = 1; i < n; i++) {
			if (pq.peek() <= time[i][0])
				pq.poll();
			pq.offer(time[i][1]);
		}

		System.out.println(pq.size());
	}
}
