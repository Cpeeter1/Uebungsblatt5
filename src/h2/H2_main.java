package h2;

public class H2_main {

	public static void main(String[] args) {

		int n = 4389492;
		int digits = 2;
		int[] a;
		a = new int[9];

		int m = n;
		digits = 0;
		if (m == 0) {
			System.out.println("n besteht aus einer Ziffer");
		} else {
			while (m > 0) {
				digits = digits + 1;
				m = m / 10;

			}
			System.out.println("n besteht aus " + digits + " Ziffern");
		}
		for (int i = 0; i < 9; i++) {
			a[9 - i - 1] = n % 10;
			n = n / 10;
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}
}