class Motorrad {

   String Marke;
   String Farbe;
   boolean Motorstatus;

   void start() {
     if (Motorstatus == true)
       System.out.println("Der Motor laeuft bereits.");
     else {
       Motorstatus = true;
       System.out.println("Der Motor ist jetzt an.");
     }
   }

   void Eigenschaften() {
     System.out.println("\nEigenschaften(): Das Motorrad ist eine " + Marke + " - Farbe "+ Farbe + ".");
     if (Motorstatus == true)
       System.out.println("Der Motor ist an.");
     else System.out.println("Der Motor ist aus.");
   }

   public static void main (String args[]) {
     Motorrad m = new Motorrad();
     m.Marke = "Yamaha RZ350";
     m.Farbe = "Gelb";
     System.out.println("\nAufruf Eigenschaften...");
     m.Eigenschaften();
     System.out.println("\nStart des Motors...");
     m.start();
     System.out.println("\nAufruf Eigenschaften...");
     m.Eigenschaften();
     System.out.println("\nStart des Motors...");
     m.start();
   }
 } 
