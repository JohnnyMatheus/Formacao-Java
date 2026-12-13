import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("X");
		String x;
		x = sc.next();
		System.out.println("Você digitou: " + x);

		System.out.println("Y");
		int y;
		y = sc.nextInt();
		System.out.println("Você digitou: " + y);

		System.out.println("z");
		double z;
		z = sc.nextDouble();
		System.out.println("Você digitou: " + z);

		Locale.setDefault(Locale.US);
		System.out.println("W");
		double w;
		w = sc.nextDouble();
		System.out.println("Você digitou: " + w);

		System.out.println("C");
		char c;
		c = sc.next().charAt(0);
		System.out.println("Você digitou: " + c);

		sc.close();
	}

}
