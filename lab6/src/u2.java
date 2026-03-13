import java.util.Scanner;

public class u2 {
	public static void main(String[] args) {
		TQueue queue = new TQueue(10);
		menu(queue);
	}
	
	public static void menu(TQueue queue) {
		System.out.println("\t\t======MENU======\n\n1.Show first element\n2.Add last element\n3.Delete first element\nAny key to exit\n\nInput key:");
		Scanner in = new Scanner(System.in);
		int key;
		
		while (true){
			cls();
			key = in.nextInt();
			switch(key) {
			case 1:
				print();
				if(queue.isEmpty()) System.out.print("The queue is empty");
				else System.out.printf("The first element od the stack: %d", queue.dataOnTop());
				break;
			case 2:
				print();
				if(queue.isFull()) System.out.print("The queue is full");
				else {
					String n;
					
					while(true) {
						print();
						System.out.print("Input new element: ");
						n = in.next();
						if(tryParseInt(n)) break;
						else {
							System.out.print("Error");
						}
					 }
					queue.enqueue(Integer.parseInt(n));
					System.out.print("\n\nElement has been added");
				}
				
				break;
			case 3:
				if(queue.isEmpty()) System.out.print("The queue is empty");
				else {
					int d = queue.dataOnTop();
					queue.dequeue();
					System.out.printf("The element '%d' has been deleted", d);
				}
				
				break;
				
			default:
				System.exit(0);
				break;
			}
		}
	}
	
	public static void print() {
		System.out.print("\n===========================\n");
	}
	
	public static void cls() {
	    try {
	        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
	    } catch (Exception E) {
	        System.out.println(E);
	    }
	}
	
	public static class TQueue{
		private int size;
		private int last;
		private int head;
		private int[] queue;
		
		public TQueue(int size) {
			this.size = size;
			queue = new int[this.size];
			
			head=-1;
			last=-1;
		}
		
		public boolean isEmpty() {
			if(head==-1) return true;
			else return false;
		}
		
		public boolean isFull() {
			if(last==size-1) return true;
			else return false;
		}
		
		public void enqueue(int new_element) {
			if(head<0) head++;
			queue[++last] = new_element;
		}
		
		public void dequeue() {
			if(head==last) {
				last=-1;
				head=-1;
			}
			else head++;
		}
		
		public int dataOnTop() {
			return queue[head];
		}
		
	}
	
	public static boolean tryParseInt(String val) {
	     try {  
	         Integer.parseInt(val);  
	         return true;  
	      } catch (NumberFormatException e) {  
	         return false;  
	      }  
	}
}