/*
 * Programmieren in Java
 */

import java.io.*;

public class GeoFigurTest 
{
	public static void main (String args[])
	{
		System.out.println("\nBerechnung der Flaechen");
		System.out.println("=======================\n");

		Rechteck r = new Rechteck();
		r.setXKoord(10);
		r.setYKoord(20);
		r.setLaengeXY(5, 7);
		r.berechneFlaeche();
		System.out.println("Flaeche des Rechteckes: \t"+r.getFlaeche()+" cm");

		Quadrat q = new Quadrat();
		q.setXKoord(20);
		q.setYKoord(20);
		q.setLaenge(5);
		q.berechneFlaeche();
		System.out.println("Flaeche des Quadrates: \t\t"+q.getFlaeche()+" cm");

		Kreis k = new Kreis();
		k.setXKoord(30);
		k.setYKoord(20);
		k.setRadius(10);
		k.berechneFlaeche();
		System.out.println("Flaeche des Kreises: \t\t"+k.getFlaeche()+" cm");

		waitForReturn();
	}

	public static void waitForReturn ()
	{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        
		try
		{
			System.out.println("\nBitte Return-Taste druecken...");
			String str = input.readLine();
		}
		catch (IOException e)
		{
		}
	}
}
