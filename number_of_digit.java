package digit_extraction;

public class number_of_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1234567;
		int count=0;
		while(n!=0) {
		
			n=n/10;
			count+=1;
		}
System.out.print(count);
	}

}
