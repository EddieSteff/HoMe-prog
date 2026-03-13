package hui1;

public class huii1 {
	public static void main(String[] args){
		
		TStudent[] students = new TStudent[4];
		
		for(int i=0; i<students.length; i++)
		{
			students[i] = create_student();
		}
		
		print();
		
		for(int i=0; i<students.length; i++) {
			students[i].show_stud();
			print();
		}
		
		print();
		
		if( isSorted_numb(students)) {
			System.out.print("Array is by number sorted");
		}
		
		else {
			System.out.print("Array is not by number sorted");
		}
		
		print();
		
		if(isSorted_name(students)) {
			System.out.print("Array is by name sorted");
		}
		
		else {
			System.out.print("Array is not by name sorted");
		}
		
	}
	
	public static class TStudent{
		int age;
		int matrNum;
		String name;
		
		public TStudent(String name, int age, int matrNum)
		{
			this.age=age;
			this.name=name;
			this.matrNum = matrNum;
		}
		
		public void show_stud() {
			System.out.printf("Name: %s", this.name);
			System.out.printf("Age: %d", this.age);
			System.out.printf("Number: %d", this.matrNum);
			
		}
		
		
	}
	
	public static void print() {
		System.out.print("\n====================\n");
	}
	
	public static TStudent create_student() {
		
		
		java.util.Scanner scanner = new java.util.Scanner(System.in);
		String name;
		int age=0;
		int matr=0;
		
		
		System.out.print("Input name: ");
		name = scanner.nextLine();
		
			try {
				System.out.print("\nInput age: ");
				age=scanner.nextInt();
			}
			catch(NumberFormatException e){
				System.out.print("Error");
				System.exit(0);
			}
			
			try {
				System.out.print("\nInput number: ");
				matr=scanner.nextInt();
			}
			catch(NumberFormatException e){
				System.out.print("Error");
				System.exit(0);
			}
			
			TStudent student= new TStudent(name, age, matr);
			
			return student;
		
	}
	

	
	public static boolean isSorted_numb(TStudent students[]){
		
		int el=students[0].matrNum;
		
		for(int i=1; i<students.length; i++)
		{
			if(el<=students[i].matrNum) {
				
				el=students[i].matrNum;
			}
			else {
				
				return false;
			}
		}
		
		return true;
		
	}
	
	
	public static boolean isSorted_name(TStudent students[]){
		for(int i=0; i< students.length-1; i++)
		{
			if(students[i].name.compareTo(students[i+1].name)>0) {
				return false;
			}
		}
						
			return true;
	}
	
	
}
