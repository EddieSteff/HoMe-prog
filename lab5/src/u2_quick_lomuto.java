
public class u2_quick_lomuto {
	public static void main(String[] args) {
		int[] arr = new int[2];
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
			
			
			sort(arr, el-1, low);
			sort(arr, high, el+1);
		}
	}
	
	public static int partition(int[]arr, int high, int low) {
		pivot(arr, high, low); // типа оптимизация (медиана)
		
		int j=low-1;		
		for(int i=low; i<=high; i++) {
			if(arr[high]>arr[i]) {
				j++;
				swap(arr, i, j);
			}			
		}		
			swap(arr, j+1, high);
			return j+1;
		
	}
	
	
	public static void pivot(int[] arr, int high, int low) {
		int mdl = (high+low)/2;
		int lst = high;
		
		if(arr[0]>arr[mdl]) swap(arr, 0, mdl);
		if(arr[lst]<arr[0]) swap(arr, lst, 0);
		if(arr[mdl]< arr[lst]) swap(arr, mdl, lst);
				
		
	}
	
	public static void swap(int[] arr, int el1, int el2) {
		int temp;
		temp=arr[el1];
		arr[el1]=arr[el2];
		arr[el2]=temp;
	}
}
