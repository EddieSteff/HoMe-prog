
public class u2_mergesort {
	
	public static void main(String[] args) {
		int[] arr= new int[10];
		
		
		for(int i=0; i< arr.length; i++) {
			arr[i] = (int) (Math.random()*20);
		}
		
		System.out.print("Generated array: \n");
		out_arr(arr);
		sort(arr, 0, arr.length-1);
		
		print();
		System.out.print("Sorted array: \n");
		out_arr(arr);
		
	}
	
	public static void sort(int[] arr, int fst, int lst) {
		if(fst<lst) {
			
			int mdl = (fst+lst)/2;
			sort(arr, fst, mdl);
			sort(arr, mdl+1, lst);
			
			merge(arr, fst, lst, mdl);
		}
	}
	
	public static void merge(int[] arr, int fst, int lst, int mdl) {
		int lim1 = mdl-fst+1;
		int lim2 = lst-mdl;
		
		int[] l_subarray = new int[lim1];
		int[] r_subarray = new int[lim2];
		
		for(int i=0; i<lim1; i++) {
			l_subarray[i] = arr[fst+i];
			
		}
		for(int j=0; j<lim2; j++) {
			r_subarray[j] = arr[mdl+1+j];
		}
		
		int i=0, j=0, k=fst;
		
		while(i < lim1 && j<lim2) {
			if(l_subarray[i]<=r_subarray[j]) {
				arr[k] = l_subarray[i];
				i++;
			}
			
			else {
				arr[k] = r_subarray[j];
				j++;
			}
			k++;
		}
		
		while (i < lim1) {
            arr[k] = l_subarray[i];
            i++;
            k++;
        }
 
        
        while (j < lim2) {
            arr[k] = r_subarray[j];
            j++;
            k++;
        }
	}
	
	public static void print() {
		System.out.println("\n======================\n");
	}
	
	public static void out_arr(int[] arr) {
		for(int i=0; i<arr.length; i++) {
			System.out.printf("%d ", arr[i]);
		}
	}
		

}
