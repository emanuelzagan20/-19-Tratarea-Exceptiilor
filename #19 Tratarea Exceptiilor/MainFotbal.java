public class MainFotbal {

	public static void main(String[] args) {

		Joc j1 = new Joc("Romania", "Franta");
		Joc j2 = new Joc("Spania", "Germania");

		j1.simuleaza();
		System.out.println("=== Rezultat joc 1 ===");
		System.out.println(j1.toString());

		j2.simuleaza();
		System.out.println("=== Rezultat joc 2 ===");
		System.out.println(j2.toString());
	}
}
