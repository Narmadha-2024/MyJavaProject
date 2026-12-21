package Main;

public class vowel_replace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       String a="narmadha";
       for(int i=0;i<a.length()-1;i++) {
    	   char ch=a.charAt(i);
    	   if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
    		   System.out.print("#");
    	   }
    	   else {
    		   System.out.print(ch);
    	   }
       }
	}

}
