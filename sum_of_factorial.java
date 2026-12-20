package digit_extraction;
import java.util.*;

public class sum_of_factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int n=3;
		
		int sum=0;
		for(int i=1;i<=n;i++) {
			int product=1;
			int m=sc.nextInt();
			for(int j=m;j>=1;j--) {
				product*=j;
			}
			sum+=product;
		}
		System.out.println(sum);

	}

}
