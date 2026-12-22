package Main;

import java.util.Scanner;

public class valid_password {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	       String password=sc.nextLine();
	       if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}")) {
	           System.out.println("Valid Password");
	       } else {
	           System.out.println("Invalid Password");
	       }
	}

}
