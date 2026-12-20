package oneDimensional_array;

import java.util.Scanner;

public class product_of_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		int product=1;
		for(int i=0;i<a.length;i++) {
			product*=a[i];
		}
		System.out.println(product);

	}

}
