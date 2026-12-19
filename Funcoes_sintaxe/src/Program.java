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
		} else {
			System.out.println("Maior = " + c);
		}

		// usando a funcao max

		int maior = max(a, b, c);

		mostraResultado(maior);

		sc.close();
	}

	public static int max(int x, int y, int z) {
		int aux;
		if (x < y && x > z) {
			aux = x;
		} else if (y > z) {
			aux = y;

		} else {
			aux = z;
		}
		return aux;
	}
	
	public static void mostraResultado(int valor) {
		System.out.println("Maior ="+ valor);
	}

}
