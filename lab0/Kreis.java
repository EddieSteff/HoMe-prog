/*
 * Programmieren in Java
 *
 */

class Kreis extends GeoFigur
{
	private int radius;

	public void setRadius (int r)
	{
		radius = r;
	}


	public float berechneFlaeche()
	{
		flaeche = (float) Math.PI * radius * radius;
		return flaeche;
	}
}
