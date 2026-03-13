import java.util.Scanner;

public class u1 {
	public static void main(String[] args) {
		TStack stack = new TStack(5);
		
		menu(stack);
		
	}
	
	public static void menu(TStack stack) {
		System.out.println("\t\t======MENU======\n\n1.Show first element\n2.Add new element\n3.Delete firs element\nAny key to exit\n\nInput key:");
		Scanner in = new Scanner(System.in);
		int key;
		
		while (true){
			cls();
			key = in.nextInt();
			switch(key) {
			case 1:
				print();
				if(stack.isEmpty()) System.out.print("The stack is empty");
				else System.out.printf("The first element od the stack: %d", stack.read_top());
				break;
			case 2:
				print();
				if(stack.isFull()) System.out.print("The stack is full");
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
					stack.push(Integer.parseInt(n));
					System.out.print("\n\nElement has been added");
				}
				
				break;
			case 3:
				if(stack.isEmpty()) System.out.print("The stack is empty");
				else {
					int d = stack.read_top();
					stack.pop();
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
	
	public static class TStack{
		private int size;
		private int[] stack_arr;
		private int head;
		
		public TStack(int size) {
			this.size = size;
			stack_arr = new int[this.size];
			head=-1;
		}
		
		public boolean isEmpty() {
			if (head==-1) return true;
			else return false;
		}
		
		public void push(int new_element) {
			stack_arr[++head] = new_element;
		}
		
		public void pop() {
			head--;
		}
		
		public int read_top() {
			return stack_arr[head];
		}
		
		public boolean isFull() {
			if (head == size-1) return true;
			else return false;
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
