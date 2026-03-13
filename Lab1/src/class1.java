
import java.util.Scanner;
public class class1 {
	enum  TColor{
		FFF0F5,
		CD853F,
		FFFFF0;		
		
	}
	
	enum TGender{
		male,
		female,
		jetfighter;
	}
	class TSchlabberwacks{
		boolean food = false;
		TColor color;
		TGender gender;
		
		void feed_monster(){
			if(food==true) System.out.println("The monster is already well-fed");
			else {
				System.out.println("Great! You've feed the monster");
				food = true;
			}
		}
		void watch_status(){
			System.out.println("\nGender: " + gender + "\nColor: " + color + "\nStatus: ");
			if(food==true) System.out.println("well-fed");
			else {System.out.println("hungry");}
		}

		public TSchlabberwacks(TColor color,TGender gender){
			this.color=color;
			this.gender=gender;
		}
		
	}

	public static void create_monsters(TSchlabberwacks[] monster){
		monster[0].gender = TGender.male;                                   
                                                  
	}
	
	public static void show_all(TSchlabberwacks[] monsters){
		System.out.println("=====Monsters=====");

		for(int i=0; i<3; i++){
			System.out.println("================\nMonster "+ i+1 + ":\n");
			monsters[i].watch_status();
		}
	}

	public static void menu(){
                TSchlabberwacks[] monsters = new TSchlabberwacks[3];
		
                Scanner in = new Scanner(System.in);
		System.out.println("\t\t======MENU======\n\n1.Show all monsters\n2.Feed 1. monster\n3.Feed 2. monster \n4.Feed 3. monster\n5.Exit\n\nInput key:");
		while(true){

			//Runtime.getRuntime().exec("cls");

			int key=in.nextInt();
			switch(key){
				case 1:
					show_all(monsters);
					break;
				
				case 2:
					
					monsters[0].feed_monster();
					break;
				
				case 3:
					monsters[1].feed_monster();
					break;
				
				case 4:
					monsters[2].feed_monster();
					break;
				
				case 5:
					System.exit(0);
					break;
				default:
					System.out.println("There are only 5 items");
					break;
			}
		}
	}
public static void main(String[] args) {
	
	}
}
