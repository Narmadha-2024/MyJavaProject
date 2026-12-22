package Main;
import java.util.regex.*;

public class search_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String s="hello123";
        Pattern p=Pattern.compile("[0-9]+");
        Matcher m=p.matcher(s);
        if(m.find()) {
        	System.out.print("number found"+m.group());
        }
	}

}
