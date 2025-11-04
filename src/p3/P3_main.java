package p3;

public class P3_main {

	public static void main(String[] args) {
		double a = -4;
		
		System.out.println("Der Betrag der eingegebenen Zahl: " +Math.abs(a));
		System.out.println("Quadrat der eingegebenen Zahl: " +Math.pow(a, 2));
		if (a % 2 == 0) {
			System.out.println("Die eingegebene Zahl ist gerade");
		} else {
			System.out.println("Die eingegebene Zahl ist ungerade");
		}
	}

}
