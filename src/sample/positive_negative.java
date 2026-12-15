package sample;

import java.util.Scanner;

public class positive_negative { 
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a;
		a= sc.nextInt();
		if (a>0) {
			System.out.println("positive");
		}
		else if(a<0) {
			System.out.println("Negative");
			
		}
		else {
			System.out.println("zero");
		}
			
			
	}
}
