package p1;

public class p1_Main {

	public static void main(String[] args) {
		int wuerfel = 4;
		if (wuerfel == 1 || wuerfel == 4) {
			System.out.println("Sie haben gewonnen!");
		} else if (wuerfel == 2) {
			System.out.println("Sie haben verloren!");
		} else if(wuerfel == 5) {
			System.out.println("Unentschieden");
		}

	}

}
