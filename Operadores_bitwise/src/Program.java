import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n1 = 89;
		int n2 = 60;
		
		System.out.println(n1 & n2);
		System.out.println(n1 | n2);
		System.out.println(n1^n2);

		
		
		Scanner sc = new Scanner(System.in);
		
		int mask =  32;
		int n = sc.nextInt();
		
		
		if((n& mask) != 0) {
			System.out.println("sexto bit is true");
		}else {
			System.out.println("sexto bit is false");
		}
		
		
	}

}
