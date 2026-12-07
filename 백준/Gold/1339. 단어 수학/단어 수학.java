import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());

		int[] alpha = new int[26];
		for (int i = 0; i < n; i++) {
			String s = br.readLine();
			int len = s.length();

			for (int j = 0; j < len; j++)
				alpha[s.charAt(j) - 'A'] += Math.pow(10, len - 1 - j);
		}

		PriorityQueue<Integer> pq = new PriorityQueue(Collections.reverseOrder());
		for (int i = 0; i < 26; i++) {
			if (alpha[i] != 0)
				pq.offer(alpha[i]);
		}

		int a = 9;
		int ans = 0;

		while (!pq.isEmpty()) {
			ans += pq.poll() * a;
			a--;
		}

		System.out.println(ans);
	}
}
