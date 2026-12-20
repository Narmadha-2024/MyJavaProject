package oneDimensional_array;

import java.util.Scanner;

public class count_odd_even_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		int odd_count=0;
		int even_count=0;
		
	   for(int i=0;i<a.length;i++) {
		   if(a[i]%2 ==0) {
			   even_count+=1;
		   }
		   else {
			   odd_count+=1;
		   }
	   }
	   System.out.println(even_count);
	   System.out.println(odd_count);

	}

}
