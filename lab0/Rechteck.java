/*
 * Programmieren in Java
 */

class Rechteck extends GeoFigur
{
	private int xLaenge;
	private int yLaenge;

	public void setLaengeXY (int xl, int yl)	{
		xLaenge = xl;
		yLaenge = yl;
	}


	public float berechneFlaeche ()	{
		flaeche = xLaenge * yLaenge;
		return flaeche;
	}
}
