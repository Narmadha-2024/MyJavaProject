package oneDimensional_array;
import java.util.*;

public class third_large_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		int max=a[0];
		int second_max=a[0];
		int third_max=a[0];
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				third_max=second_max;
				second_max=max;
				max=a[i];	
			}
			else if(a[i]>second_max && a[i]<max) {
			   third_max=second_max;
			   second_max=a[i];	
			}
			else if(a[i]>third_max && a[i]<second_max) {
				third_max=a[i];
			}
		}
		System.out.println(max);
		System.out.println(second_max);
		System.out.println(third_max);
		
		

	}

}
