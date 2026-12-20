package oneDimensional_array;

public class move_zero_to_end_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {0,5,0,3,8,0,2};
		int n=a.length;
		int m=a.length-1;
		for(int i=0;i<n;i++) {
			
				if(a[i]!=0) {
					continue;
				}
				else {
					for(int k=i;k<n-1;k++) {
						a[k]=a[k+1];
					}
					a[m]=0;
					
				}
			
			
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		

	}

}
