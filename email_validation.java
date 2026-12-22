package Main;

import java.util.Scanner;

public class email_validation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	       String email=sc.nextLine();
	       if(email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z]+\\.[a-z]{3,}")) {
	    	   System.out.println("valid email");
	    	   
	       }
	       else {
	    	   System.out.println("not valid email");
	       }
	}

}
