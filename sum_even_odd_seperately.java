package digit_extraction;

public class sum_even_odd_seperately {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int even_count=0;
		int odd_count=0;
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				even_count+=i;
			}
			else {
				odd_count+=i;
			}
		}
		System.out.println(even_count);
		System.out.println(odd_count);

	}

}
