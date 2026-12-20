package oneDimensional_array;
import java.util.*;
public class left_rotate_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {1,2,3,4,5};
		int n=a.length;
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		for(int i=0;i<m;i++) {
			int temp=a[0];
			for(int j=0;j<n-1;j++) {
				a[j]=a[j+1];
				
			}
			a[n-1]=temp;
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}

	}

}
