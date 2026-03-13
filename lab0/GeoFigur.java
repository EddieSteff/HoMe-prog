/*
 * Programmieren in Java
 */

public abstract class GeoFigur
{
	private int xKoord;
	private int yKoord;
	protected float flaeche;

	public void setXKoord (int x)	{
		xKoord = x;
	}

	public int getXKoord ()	{
		return xKoord;
	}

	public void setYKoord (int y)	{
		yKoord = y;
	}

	public int getYKoord ()	{
		return yKoord;
	}

	abstract public float berechneFlaeche();

	public float getFlaeche ()	{
		return flaeche;
	}
}
