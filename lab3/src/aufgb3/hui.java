package aufgb3;

public class hui {

	public static void main(String[] args) {
		java.util.Scanner scanner = new java.util.Scanner(System.in);
		
		int a, b, c;
		
		System.out.print("Input side a: ");
		a = scanner.nextInt();
		print();
		System.out.print("\nInput side b: ");
		b = scanner.nextInt();
		print();
		System.out.print("\nInput side c: ");
		c = scanner.nextInt();
		print();
		
		TTriangle triangle = new TTriangle(a, b, c);
		if (triangle.istriangle()) System.out.print("This triangle is correct");
		else System.out.print("This triangle is degenerate");
	}
	
	public static void print() {
		System.out.print("\n====================\n");
	}
	
	public static class TTriangle{
		static int a, b, c;
		
		public TTriangle(int a, int b, int c) {
			this.a = a;
			this.b = b;
			this.c = c;
		}
		
		public static boolean istriangle() {
			if ((a >= b + c) || (b >= a + c) || (c >= a + b) && a!=0 && b!=0 && c!=0) return false;
			else return true;
		}
	}
}
