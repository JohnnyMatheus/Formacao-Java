package do_while;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Fazer um programa para ler uma temperatura em Celsius e mostrar o equivalente
		// em Fahrenheit.
		// Perguntar se o usuário deseja repetir(s/n). Caso o usuário digite "s",
		// repetir o programa.

		// Fórmula f = 9*c/5 + 32
		System.out.flush();
		Scanner sc = new Scanner(System.in);
		char pergunta = 's';

		do {
			System.out.print("Digite a temperatura em Celsius: ");
			double c = sc.nextDouble();
			double f = 9 * c / 5 + 32;
			System.out.println(f);
			System.out.println("Deseja continuar s ou n");
			pergunta = sc.next().charAt(0);

		} while (pergunta != 'n');
		sc.close();
	}

}
