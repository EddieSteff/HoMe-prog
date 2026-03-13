import java.util.Arrays;

public class u2 {

	public static void main(String[] args) {
		java.util.Scanner scanner = new java.util.Scanner(System.in);
		
		int[][] arr1;
		int[][] arr2;
		int[][] res;
		
		String column1;
		String string1;
		String column2;
		
		int cl1, st1, cl2;
		
		while (true) {
			System.out.print("Input number of collumns of the first matrix: ");
			column1=scanner.next();
			if(!tryParseInt(column1)&&Integer.parseInt(column1)>6) System.out.print("Error");
			
			System.out.print("\nInput number of strings of the first matrix: ");
			string1=scanner.next();
			if(!tryParseInt(string1)&&Integer.parseInt(string1)>6) System.out.print("Error");
			
			System.out.print("\nInput number of collumns of the second matrix: ");
			column2=scanner.next();
			if(!tryParseInt(column2)&&Integer.parseInt(column2)>6) System.out.print("Error");
			else break;
		}
		
		cl1=Integer.parseInt(column1);
		st1=Integer.parseInt(string1);
		cl2=Integer.parseInt(column2);
		
		arr1=rand(cl1, st1);
		arr2=rand(cl2, cl1);
		
		printt();
		System.out.print("First matrix:\n");
		out_arr(arr1, cl1, st1);
		printt();
		System.out.print("Second matrix:\n");
		out_arr(arr2, cl2, cl1);
		
		res=mult_matr(arr1, arr2, cl1, cl2, st1);
		printt();
		System.out.print("Result:\n");
		out_arr(res, cl2, st1);
	}
	
	public static int[][] rand(int collumns, int strings){
		int[][] arr = new int[strings][collumns];
		
		for(int i=0; i<strings; i++) {
			for(int j=0; j<collumns; j++) {
				arr[i][j]=(int) (Math.random()*20-10);
			}
		}
		
		return arr;
	}
	
	public static int[][] mult_matr(int[][]arr1, int[][]arr2, int cl1, int cl2, int st1){
		int res[][] = new int[st1][cl2];
		for(int[]innerArr:res) {
			Arrays.fill(innerArr, 0);
		}
		
		for(int i=0; i<st1; i++) {
			for(int j=0; j<cl2; j++) {
				for(int k=0; k<cl1; k++) {
				res[i][j]+=arr1[i][k]*arr2[k][j];
				}
			}
		}
		
		return res;
	}
	
	public static void out_arr(int[][]arr, int cl, int st) {
		for(int i=0; i<st; i++)
		{
			for(int j=0; j<cl; j++) {
				System.out.printf("%d ", arr[i][j]);
			}
			
			System.out.print("\n");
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
	
	public static void printt() {
		System.out.print("\n===========================\n");
	}
	
}
