public class Schlabberwack01 {
    
    public String Name,Geschlecht;
    public boolean Hunger;
    
    public static void main(String args[]) {
        
        Schlabberwack01 Ungeheuer1 = new Schlabberwack01();
        Schlabberwack01 Ungeheuer2 = new Schlabberwack01();
        Schlabberwack01 Ungeheuer3 = new Schlabberwack01();
        
        // setzen der Eigenschaften (Attribute) der Schlabberwacks
        Ungeheuer1.Name = "Alfred";
        Ungeheuer1.Geschlecht = "maennlich";
        Ungeheuer1.Hunger = true;
        
        Ungeheuer2.Name = "Inge";
        Ungeheuer2.Geschlecht = "weiblich";
        Ungeheuer2.Hunger = false;
        
        // Aufruf (Ausgabe) der Attribute der Schlabberwacks
        System.out.println("Aufruf der Eigenschaften der Schlabberwacks: ");
        Ungeheuer1.Eigenschaften();
        Ungeheuer2.Eigenschaften();
        
        System.out.println("\n .... hhmmm, es gibt was zu essen ... ");
        System.out.print(Ungeheuer1.Name + ": ");
        Ungeheuer1.essen();
        System.out.print(Ungeheuer2.Name + ": ");
        Ungeheuer2.essen();
        
        // Aufruf (Ausgabe) der Attribute der Schlabberwacks
        System.out.println("\nAufruf der Eigenschaften der Schlabberwacks: ");
        Ungeheuer1.Eigenschaften();
        Ungeheuer2.Eigenschaften();
    }
    
    public void Eigenschaften(){
        System.out.println("Der Schlabberwack " + Name + " ist " + Geschlecht + " !");
        if (Hunger == true)
            System.out.println(Name + " ist hungrig!");
        else
            System.out.println(Name + " ist satt.");
    }
    
    public void essen(){
        if (Hunger == false)
            System.out.println("Danke - schon gespeist.");
        else {
            System.out.println("Hmm, ein Student!");
            Hunger = false;
        }   
    }
}