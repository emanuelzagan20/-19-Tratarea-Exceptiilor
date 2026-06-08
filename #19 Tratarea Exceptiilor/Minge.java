public class Minge {

	private int x;
	private int y;

	Minge(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void suteaza(CoordinateGenerator gen) throws Out, Gol, Corner {
		int newX = gen.generateX();
		int newY = gen.generateY();
		x = newX;
		y = newY;

		if(y == 0 || y == 50)
			throw new Out();

		boolean eGol = (x == 0 || x == 100) && y >= 20 && y <= 30;
		if(eGol == true)
			throw new Gol();

		boolean eCorner = (x == 0 || x == 100) && ((y > 0 && y < 20) || (y > 30 && y < 50));
		if(eCorner == true)
			throw new Corner();
	}
}
