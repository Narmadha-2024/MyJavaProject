package Main;

public class count_number_in_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello@123";
		int sum=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isDigit(ch)) {
				sum+=Character.getNumericValue(ch);
			}
		}
		System.out.println(sum);

	}

}
