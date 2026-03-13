public class ub1 {
	public static void main(String[] args) {
		java.util.Scanner scanner = new java.util.Scanner(System.in);
		
		double[] vector1;
		double[] vector2;
		String numb;
		int elements;
		
		while(true) {
			System.out.print("Input number of elements: \n");
			numb = scanner.next();
			
			if(tryParseInt(numb)) {
				elements= Integer.parseInt(numb);
				break;
			}
			else {
				System.out.print("\nError \n");
				printt();
			}
			
		}
		
		printt();
		System.out.println("The first vector:");
		vector1=rand(elements);
		printt();
		System.out.println("The second vector:");
		vector2=rand(elements);
		
		sclar_prod(vector1, vector2);
		
	}
	
	public static boolean tryParseInt(String val) {
	     try {  
	         Integer.parseInt(val);  
	         return true;  
	      } catch (NumberFormatException e) {  
	         return false;  
	      }  
	}
	
	public static void printt() {
		System.out.print("\n===========================\n");
	}
	
	public static double[] rand(int n) {
		double[] vector = new double[n];
		for(int i=0; i<n; i++) {
			vector[i]= Math.random()*20 - 10;
			String formattedDouble = String.format("%.3f",vector[i]);
			System.out.printf("%s ",formattedDouble);
		}
		return vector;
	}
	
	public static void sclar_prod(double[] vector1, double[] vector2) {
		double prod=0;
		for(int i=0; i<vector1.length; i++)
		{
			prod+=vector1[i]*vector2[i];
		}
		printt();
		String formattedDouble = String.format("%.3f",prod);
		System.out.printf("Scalar product of vectors is %s", formattedDouble);
	}
}
