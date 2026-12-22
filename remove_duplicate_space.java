package Main;

public class remove_duplicate_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String s = "hello     java    world";

	        s = s.replaceAll("\\s+", " ");

	        System.out.println(s);

	}

}
