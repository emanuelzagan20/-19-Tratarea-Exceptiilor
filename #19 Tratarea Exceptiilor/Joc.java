public class Joc {

	private String echipa1;
	private String echipa2;
	private int goluri1;
	private int goluri2;
	private int nrOut;
	private int nrCorner;

	Joc(String e1, String e2) {
		echipa1 = e1;
		echipa2 = e2;
		goluri1 = 0;
		goluri2 = 0;
		nrOut = 0;
		nrCorner = 0;
	}

	public String toString() {
		String rez = echipa1 + " " + goluri1 + " - " + goluri2 + " " + echipa2;
		rez = rez + "\nout-uri: " + nrOut;
		rez = rez + "\ncornere: " + nrCorner;
		return rez;
	}

	public void simuleaza() {
		CoordinateGenerator gen = new CoordinateGenerator();
		Minge m = new Minge(50, 25);
		int i = 0;

		while(i < 1000) {
			try {
				m.suteaza(gen);
				System.out.println(echipa1 + " - " + echipa2 + " : Mingea se afla la coordonatele (" + m.getX() + "," + m.getY() + ")");
			} catch(Gol g) {
				int cx = m.getX();
				if(cx == 0) {
					goluri2++;
					System.out.println("GOL pentru " + echipa2);
				} else {
					goluri1++;
					System.out.println("GOL pentru " + echipa1);
				}
				m = new Minge(50, 25);
			} catch(Out o) {
				nrOut++;
				int ox = m.getX();
				int oy = m.getY();
				System.out.println("OUT!");
				m = new Minge(ox, oy);
			} catch(Corner c) {
				nrCorner++;
				int cx = m.getX();
				int cy = m.getY();
				int coltX = 0;
				int coltY = 0;
				if(cx == 100)
					coltX = 100;
				if(cy > 25)
					coltY = 50;
				System.out.println("CORNER!");
				m = new Minge(coltX, coltY);
			}
			i++;
		}
	}
}
