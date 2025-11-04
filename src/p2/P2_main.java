package p2;

public class P2_main {

	public static void main(String[] args) {
		int a = 50;
		int b = 50;
		int c = 100;
		int d = 0;
		boolean e1 = a == b;
		boolean e2 = (a == b) || (a == c);
		boolean e3 = a + b >= c;
		boolean e4 = a + b + c >= 100;
		if (e1 == true) {
			d++;
		}
		if (e2 == true) {
			d++;
		}
		if (e3 == true) {
			d++;
		}
		if (e4 == true) {
			d++;
		}
		System.out.println(d);
	}

}
