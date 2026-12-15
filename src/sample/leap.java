package sample;
import java.util.*;


public class leap {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a;
			a=sc. nextInt();
			if(a%4==0 && a%100!=0) {
				System.out.println("leap year");
			}else {
				System.out.println("not leap");
			}
		}
	
}
