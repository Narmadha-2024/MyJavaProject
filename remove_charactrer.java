package Main;

public class remove_charactrer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuilder sc=new StringBuilder("hello@123");
		for(int i=0;i<sc.length();i++) {
			char ch=sc.charAt(i);
			if(!Character.isLetter(ch)) {
				sc.deleteCharAt(i);
				i--;
			}
			
		}
		System.out.print(sc);

	}

}
