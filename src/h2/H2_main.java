package h2;

public class H2_main {

	public static void main(String[] args) {
		int jahr = 1600;
		boolean schalt = false;
		
		if (jahr % 400 == 0) {
			schalt = true;
		} else if(jahr % 100 == 0) {
			schalt = false;
		} else if(jahr % 4 == 0) {
			schalt = true;
		} //man braucht hier kein else, weil schalt als false initialisiert wurde, also wenn keine Bedingung zutrifft bleibt schalt false
		System.out.println(schalt);
	}
		
}
