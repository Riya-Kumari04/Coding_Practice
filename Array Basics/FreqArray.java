import java.util.*;

public class FreqArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int[] freq = new int[n];
		for (int i = 0; i < n; i++) {
			int index = arr[i] - 1;
			freq[index]++;
		}
		for (int i = 0; i < n; i++) {
			System.out.print(freq[i] + " ");
		}

	}
}