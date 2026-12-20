package oneDimensional_array;

import java.util.Scanner;

public class second_large_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		int max=a[0];
		int second_max=a[0];
		
		for(int i=1;i<a.length;i++) {
			if(a[i]>max) {
				second_max=max;
				max=a[i];
				
			}
		}
		System.out.println(max);
		System.out.println(second_max);
	}

}
