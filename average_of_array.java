package oneDimensional_array;

import java.util.Scanner;

public class average_of_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		int total=a.length;
		double average=(double)sum/total;
		System.out.println(average);

	}

}
