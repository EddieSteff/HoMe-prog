/* Laufschrift.java - einfache Animation */

import java.awt.*;
import java.applet.Applet;

public class Laufschrift extends Applet implements Runnable       
{
  /** Objekte für Text, Puffer, Graphikkontext... */
  String      text;
  Image       textImage;
  Graphics    gr;
  Color       color = Color.white;
  Font        font;
  FontMetrics fm;


  /** Separater Thread für die Animation */
  Thread    scroller;

  /* Koordinaten, Farbe, Verzögerung */
  int    w, h;            
  int    x = bounds().width/2;
  int    y = bounds().height/2;
  int    delay, delay_save;


  /** Text und Verzögerung ermitteln */
  void getParameters() {
    try {
      text = getParameter( "text" );        
      if (text == null) 
       text = "Die Schrift läuft und läuft und läuft...";
      delay = Integer.parseInt(getParameter( "delay" ));
    }
    catch( Exception e ) { delay = 50; }
  }

  /** Farben und Font setzen, Text einmal zeichnen */
  public void init() {
    setBackground( Color.red );
    getParameters();
    font = new Font( "TimesRoman", Font.ITALIC, 20 );
    fm = getToolkit().getFontMetrics( font );   
    w = fm.stringWidth( text );
    h = fm.getHeight();
    x = bounds().width;
    y = (bounds().height-h)/2;
    textImage = createImage( w, h );            
    gr = textImage.getGraphics();               
    gr.setFont( font );
    buildTextImage();
  }

  /** Puffer-Image neu aufbauen */
  private void buildTextImage() {
    gr.setColor( Color.red );
    gr.fillRect( 0, 0, w, h );
    gr.setColor( color );
    gr.drawString( text, 0, fm.getAscent() );   
  }

  /** Animation starten */
  public void start() {
    if (scroller == null) {
       scroller = new Thread(this);
       scroller.start();
    }
    paint( getGraphics() );
  }

  /** Animation anhalten */
  public void stop() {
    if (scroller != null) {
      scroller.stop(); 
      scroller = null;
    }
  }

  /** während der Animation zeichnen */
  public void update( Graphics g ) {
    g.drawImage( textImage, x, y, w, h, this );   
    g.clearRect( x+w, y, 40, h );                 
  }

  /** alles neu zeichnen */
  public void paint( Graphics g ) {
    /* statische Anteile */
    g.clearRect( 0, 0, bounds().width, bounds().height );
    y = (bounds().height-h)/2;
    /* Puffer-Image mit Text an Position (x,y) */
    g.drawImage( textImage, x, y, w, h, this );
  }

  /** neue Position berechnen */
  public void run() {
    try {
      while (true) {
        /* schrittweise nach links, dann rechts */
        x--; 
        if (x < -w) x = bounds().width;
        /* zeichnen und etwas warten */
        repaint();
        scroller.sleep( delay );          
      }
    }
    catch( InterruptedException e ) {
      scroller.stop(); scroller = null;
    }
  }

  /** Maustaste gedrückt: 4x schneller, neue Farbe */
  public boolean mouseDown( Event e, int x, int y ) {
     delay_save = delay;
     delay = delay/4;
     color = Color.getHSBColor(   
                 (float) Math.random(), 1.0F, 1.0F );
     buildTextImage();
     return true;
  }

  /** und wieder langsamer */
  public boolean mouseUp( Event e, int x, int y ) {
     delay = delay_save;
     return true;
  }
} /* class Laufschrift */

