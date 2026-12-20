package oneDimensional_array;
import java.util.ArrayList;


import java.util.Scanner;

public class remove_duplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		int n=a.length;
		
		
		for(int i=0;i<5;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(a[i]==a[j]) {
					for(int k=j;k<n-1;k++) {
						a[k]=a[k+1];
					}
					n--;
					j--;
				
					
				}
			
			}
			
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}

	}

}
