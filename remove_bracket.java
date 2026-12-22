/*package Main;

public class remove_bracket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        StringBuilder sc=new StringBuilder("[a+b]-(b+C)");
        for(int i=0;i<sc.length();i++) {
        	char ch=sc.charAt(i);
        	if(ch=='('||ch==')'||ch=='}'||ch=='{'||ch=='['||ch==']') {
        		sc.deleteCharAt(i);
        		i--;
        	}
        }
        System.out.print(sc);
	}

}*/

package Main;
public class remove_bracket {
    public static void main(String[] args) {

        String s = "(hello) [world] {java}";

        s = s.replace("(", "");
        s = s.replace(")", "");
        s = s.replace("[", "");
        s = s.replace("]", "");
        s = s.replace("{", "");
        s = s.replace("}", "");

        System.out.println(s);
    }
}
