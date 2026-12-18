package While;

import java.util.Scanner;

public class Program2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int x = sc.nextInt();
		int soma = 0;

		while (x != 0) {
			soma += x;
			System.out.println("Informe outro número: ");
			x = sc.nextInt();
		}
		
		System.out.println("A soma de todos os número digitados = " + soma);

	}

}
