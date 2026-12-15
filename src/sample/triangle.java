package sample;

import java.util.Scanner;

public class triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter sides of triangle");

	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        int c = sc.nextInt();
	        if((a>0 )&&( b>0) && (c>0)) {
	        	if(((a+b)>c) &&( (b+c)>a) &&( (a+c)>b) ) {
	        		System.out.println("Forms triangle");
	        		
	        	}
	        	else {
	    	        System.out.println(" not Forms triangle");
	    	        }
	        	
	        	
        		
	        }
	        else {
	            System.out.println("Sides must be greater than zero");
	        }
	}

}
