package h3;

public class H3_main {

	public static void main(String[] args) {
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istVoll = fix >= max;
		int temp;

		if (fix < max && ((max - fix) >= wartend)) {
			if (wartend > 0) {
				fix += wartend;
				wartend = 0;
				if (fix == max) {
					istVoll = true;
				} else {
					istVoll = false;
				}
			} else {
				System.out.println("Es gibt keine Wartenden");
			}
		} else if (fix < max && ((max - fix) < wartend)) {
			if (wartend > 0) {
				temp = fix;
				fix = max;
				wartend -= (max - temp);
				istVoll = true;
			} else {
				System.out.println("Es gibt keine Wartenden");
			}
		}
		System.out.println("Belegte Fixplätze: " + fix);
		System.out.println("Wartende übrig: " + wartend);
		System.out.println("Ist Voll? " + istVoll);
	}
}
