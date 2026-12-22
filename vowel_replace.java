package Main;

public class vowel_replace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           	String s="hello";
           	String result=s.replaceAll("[aeiouAEIOU]","\\$");
           	System.out.println(result);
	}

}
