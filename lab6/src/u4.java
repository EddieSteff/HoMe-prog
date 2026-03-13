import java.util.Scanner;

public class u4 {
	
	public static void main(String[] args) {
		menu();
	}
	
	public static void menu() {
		TDblList<Integer> list = new TDblList<Integer>();
		
		System.out.println("\t\t======MENU======\n\n1.Show the whole list\n2.Add first element \n3.Add last element \n4.Add element after exact position\n5.Delete first element\n6.Delete last element\n7.Delete element at exact position\n8.Clear list\n9.Find elementAny key to exit\n\nInput key:");
		Scanner in = new Scanner(System.in);
		int key;
		String element;
		String pos_num;
		
		while (true){
			print();
			key = in.nextInt();
			switch(key) {
			case 1:
				
				list.display();
				break;
			case 2:
				
				while(true) {
					print();
					System.out.print("Input number: ");
					element = in.next();
					
					if(!tryParseInt(element)) System.out.print("\nError");
					else break;
				}
				
				list.add(Integer.parseInt(element), TPosition.HEAD, 0);
				print();
				System.out.print("Element has been added");
				break;
			case 3:
				
				while(true) {
					print();
					System.out.print("Input number: ");
					element = in.next();
					
					if(!tryParseInt(element)) System.out.print("\nWrong element");
					else break;
				}
				
				list.add(Integer.parseInt(element), TPosition.LAST, 0);
				print();
				System.out.print("Element has been added");
				break;
				
			case 4:
				if(list.isEmpty()) System.out.print("\nThe list is empty");
				else {
					while(true) {
						print();
						System.out.print("Input number: ");
						element = in.next();
						System.out.print("\nInput position: ");
						pos_num = in.next();
					
						if(!tryParseInt(element)) System.out.print("\nWrong element");
						if(!tryParseInt(pos_num)&&(Integer.parseInt(pos_num)<=0)) System.out.print("\nWrong position");
						else break;
					}
				
					list.add(Integer.parseInt(element)-1	, TPosition.MIDDLE, Integer.parseInt(pos_num)-1);
					print();
					System.out.print("Element has been added");
				}
				break;
				
			case 5:
				if(list.isEmpty()) System.out.print("\nThe list is empty");
				else list.del(0, TPosition.HEAD);
				break;
				
			case 6:
				if(list.isEmpty()) System.out.print("\nThe list is empty");
				else list.del(0, TPosition.LAST);
				
			case 7:
				if(list.isEmpty()) System.out.print("\nThe list is empty");
				else {
				while(true) {
					print();
					System.out.print("\nInput position: ");
					pos_num = in.next();
					if(!tryParseInt(pos_num)&&(Integer.parseInt(pos_num)>=0)) System.out.print("\nWrong position");
					else break;
				}
				
				list.del(Integer.parseInt(pos_num), TPosition.MIDDLE);
				}
				break;
				
			case 8:
				list.clear();
				
			case 9:
				if(!list.isEmpty()) {
				while(true) {
					print();
					System.out.print("\nInput element to find: ");
					element = in.next();
					if(!tryParseInt(element)) System.out.print("\nWrong input");
					else break;
				}
				
				if(!list.find(Integer.parseInt(element))) System.out.print("\nElement is is absent");
				}
				else System.out.print("\nThe list is empty");
				break;
				
			default:
				System.exit(0);
				break;
			}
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
	
	public static void print() {
		System.out.print("\n=======================================\n");
	}
	
	enum TPosition
	{
		HEAD, MIDDLE, LAST
	};
	
	public static class TDblNode<TItem>{
		public TDblNode<TItem> prev;
		public TDblNode<TItem> next;
		public TItem element;
	}
	
	public static class TDblList<TItem>{
		private TDblNode<TItem> head;
		private TDblNode<TItem> current;
		
		public boolean isEmpty() {
			if(head==null) return true;
			else return false;
		}
		
		public void goposnum(int pos_num) {
			current = head;
			while((current.next!=null)&&(pos_num>=0)) {
				current.prev = current;
				current=current.next;				
			}
		}
		
		public void add(TItem new_element, TPosition pos, int pos_num){
			TDblNode<TItem> new_item = new TDblNode<TItem>();
			new_item.element = new_element;
			if(head==null) current =new_item;
			if((pos == TPosition.MIDDLE)&&(pos_num==0)) pos = TPosition.HEAD;
			
			switch(pos) {
				case HEAD:
					head.next=new_item;
					new_item.next = head;
					
					
					
					
					break;
					
				case MIDDLE:
					goposnum(pos_num);
					new_item.prev = current.next;
					current.next = new_item;
					break;
					
				case LAST:
					golast();
					current.next=new_item;
					new_item.prev = current;
					break;
			}
			
		}
		
		public void golast() {
			current = head;
			while(current.next!=null) {
				current.prev = current;
				current=current.next;	
			}
		}
		
		public void display() {
			if(isEmpty()) System.out.print("\n\nList is empty\n\n");
			else {
				System.out.println("Elements of the list:");
				for(current = head; current!=null; current=current.next) {
					System.out.printf("%s ", current.element);
				}
			}
		}
		
		public void del(int pos_num, TPosition pos) {
			if((pos == TPosition.MIDDLE)&&(pos_num==0)) pos = TPosition.HEAD;
			
			switch(pos) {
			case HEAD:
				head = head.next;
				head.prev = null;
				break;
			
			case MIDDLE:
				goposnum(pos_num);
				current.next.prev = current.prev.next;
				break;
				
			case LAST:
				golast();
				current.prev.next = null;
				break;
				
			}
		}
		
		public void clear() {
			while(!isEmpty()) del(0, TPosition.HEAD);
		}
		
		public boolean find(TItem tofind) {
			current = head;
			int i=1;
			while((current.element!=tofind)&&(current.next!=null)) {
				current.prev = current;
				current=current.next;
				i++;
			}
			
			if(current.element!=tofind) return false;
			else {
				System.out.printf("Index: %d",i);
				return true;
			
		}
	}
}
	
}
