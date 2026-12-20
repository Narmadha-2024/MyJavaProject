package oneDimensional_array;

import java.util.Scanner;

public class right_rotate_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {1,2,3,4,5};
		int n=a.length;
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		for(int i=0;i<m;i++) {
			int temp=a[4];
			  for(int j = n-1; j > 0; j--) {
	                a[j] = a[j-1];
	            }
			  a[0] = temp;
			
			
		}
		for(int i=0;i<n;i++) {
		System.out.print(a[i]+" ");
		}

	}

}
