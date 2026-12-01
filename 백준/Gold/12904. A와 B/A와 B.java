import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder s = new StringBuilder(br.readLine());
		StringBuilder t = new StringBuilder(br.readLine());

		while (s.length() < t.length()) {
			int len = t.length();
			if (t.charAt(len - 1) == 'A')
				t.deleteCharAt(len - 1);
			else
				t.deleteCharAt(len - 1).reverse();
		}

		if (s.toString().equals(t.toString()))
			System.out.println(1);
		else
			System.out.println(0);
	}
}
