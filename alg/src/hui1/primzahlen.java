package hui1;

public class primzahlen {
	public static void main(String[] args) {
		
		java.util.Scanner scanner = new java.util.Scanner(System.in);
		
		boolean[] arr;
		int numbers, j=0;
		
		System.out.print("Input n: ");
		
		String n=scanner.nextLine();
		
		while(!tryParseInt(n))
		{
			System.out.print("\n\nWrong input!\n\n");
			System.out.print("Input n: ");
			
			 n=scanner.nextLine();
		
		}
		
		numbers = getInteger(n);
		arr=pr_num(numbers);
		
		System.out.print("\n=========================\nPrime numbers:\n");
		for(int i=2; i<arr.length; i++) {
			if(arr[i]) {
				System.out.printf("%d ", i);
				j++;
			}
		}
		
		System.out.printf("\n=========================\nTotal amount of numbers: %d", j);
	}
	
	public static boolean[] pr_num(int n) {
		boolean[] arr = new boolean[n];
		
		for(int i=0; i<n; i++) {
			arr[i]=true;
		}
		
		for(int i=2; i<n; i++) {
			
			
			for(int j=i*i; j<n; j++){
				if(!arr[i]) continue;
				
				if((j*i<=n-1)&&(i*i<=n-1)) {
					arr[i*j]=false;
				}
			}
		}
		
		return arr;
	}
	
	public static boolean tryParseInt(String val) {
	     try {  
	         Integer.parseInt(val);  
	         return true;  
	      } catch (NumberFormatException e) {  
	         return false;  
	      }  
	}
	
	public static int getInteger(String val) {
		return Integer.parseInt(val);
	}
}
