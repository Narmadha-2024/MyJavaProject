package Main;

public class remove_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         StringBuilder sc=new StringBuilder("hello world");
         for(int i=0;i<sc.length();i++) {
        	 char ch=sc.charAt(i);
        	 if(ch==' ') {
        		 sc.deleteCharAt(i);
        		 i--;
        	 }
         }
        System.out.print(sc);
	}

}
