import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
		PriorityQueue<Integer> min = new PriorityQueue<>(Collections.reverseOrder());

		int n = Integer.parseInt(br.readLine());

		int sum = 0;
		for (int i = 0; i < n; i++) {
			int x = Integer.parseInt(br.readLine());

			if (x == 1)
				sum++;
			else if (x > 1)
				max.offer(x);
			else
				min.offer(-x);
		}

		while (!max.isEmpty()) {
			int x = max.poll();
			if (max.isEmpty())
				sum += x;
			else {
				int y = max.poll();
				sum += x * y;
			}
		}

		while (!min.isEmpty()) {
			int x = min.poll();
			if (min.isEmpty())
				sum -= x;
			else {
				int y = min.poll();
				sum += x * y;
			}
		}

		System.out.println(sum);
	}
}
