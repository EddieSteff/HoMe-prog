
public class u2_quick_hoar {
	public static void main(String[] args) {
		int[] arr = new int[5];
		for(int i=0; i<arr.length; i++) {
			arr[i]=(int) (Math.random()*100);
		}
		
		System.out.print("Generated array: \n");
		out_arr(arr);
		
		sort(arr, arr.length-1, 0);
		
		print();
		System.out.print("Sorted array: \n");
		out_arr(arr);
		
		
		
	}
	
	public static void print() {
		System.out.println("\n======================\n");
	}
	
	public static void out_arr(int[] arr) {
		for(int i=0; i<arr.length; i++) {
			System.out.printf("%d ", arr[i]);
		}
	}
	
	
	public static void sort(int[]arr, int high, int low) {
		if(low<high) {
			
			int el = partition(arr, high, low);
			
			
			sort(arr, el, low);
			sort(arr, high, el+1);
		}
	}
	
	public static int partition(int[]arr, int high, int low) {
		int pivot = arr[(high+low)/2];
		
		int j=low;
		int i= high;
		
		do {
			while (arr[j]<pivot)
				j++;
			while (arr[i]>pivot)
				i--;
			if(j<=i)
			{
				swap(arr, i, j);
			}
		}while(j<i);
		
		return i;
	}
	
	
	
	
	public static void swap(int[] arr, int el1, int el2) {
		int temp;
		temp=arr[el1];
		arr[el1]=arr[el2];
		arr[el2]=temp;
	}
}
