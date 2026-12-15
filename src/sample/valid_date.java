package sample;

import java.util.Scanner;

public class valid_date {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter date(dd/mm/yy)");
	        String date=sc.nextLine();
	        if(date.matches("(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/[0-9]{2}")) { 
	        	System.out.println("valid date");
	        	
	        	
	        }
	        else {
	        System.out.println("invalid date");
	        }

	    
	}

}
