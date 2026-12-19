import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.println("Entre com 3 números: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();

		if (a > b && a > c) {
			System.out.println("Maior = " + a);

		} else if (b > c) {
			System.out.println("Maior = " + b);
		}else {
			System.out.println("Maior = "+ c);
		}

		sc.close();
	}

}
