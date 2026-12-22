package Main;

public class toggle_in_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>'A'&& ch<'Z') {
				ch=Character.toLowerCase(ch);
			}
			else {
				ch=Character.toUpperCase(ch);
			}
			result+=ch;
		}
		System.out.println(result);

	}

}


/*StringBuilder s = new StringBuilder("hello");

for (int i = 0; i < s.length(); i++) {

    char ch = s.charAt(i);

    if (Character.isUpperCase(ch)) {
        s.setCharAt(i, Character.toLowerCase(ch));
    }
    else {
        s.setCharAt(i, Character.toUpperCase(ch));
    }
}

System.out.println(s);*/    //another method
