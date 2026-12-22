package Main;
import java.util.*;

public class valid_mobile_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       String mobiles=sc.nextLine();
       if(mobiles.matches("[0-9]{10}")) {
    	   System.out.println("valid number");
    	   
       }
       else {
    	   System.out.println("not valid number");
       }
	}

}
