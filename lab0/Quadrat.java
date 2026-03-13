/*
 * Programmieren in Java
 *
 */

class Quadrat extends GeoFigur
{
	private int laenge;

	public void setLaenge (int l)
	{
		laenge = l;
	}


	public float berechneFlaeche ()
	{
		flaeche = laenge * laenge;
		return flaeche;
	}
}
