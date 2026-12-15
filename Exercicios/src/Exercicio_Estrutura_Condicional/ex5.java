package Exercicio_Estrutura_Condicional;

import java.util.Locale;
import java.util.Scanner;

public class ex5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Com base na tabela abaixo, escreva um programa que leia o código de um
		// item e a quantidade deste item. A seguir, calcule e mostre o valor da conta a
		// pagar.
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.printf("%-8s %-18s %10s%n", "CODIGO", "ESPECIFICAÇÃO", "PREÇO");
		System.out.printf("%-8d %-18s %10s%n", 1, "Cachorro Quente", "R$ 4.00");
		System.out.printf("%-8d %-18s %10s%n", 2, "X-Salada", "R$ 4.50");
		System.out.printf("%-8d %-18s %10s%n", 3, "X-Bacon", "R$ 5.00");
		System.out.printf("%-8d %-18s %10s%n", 4, "Torrada simples", "R$ 2.00");
		System.out.printf("%-8d %-18s %10s%n", 5, "Refrigerante", "R$ 1.50");

		IO.print("Informe o Código: ");
		int codigo = sc.nextInt();
		IO.print("Quantidade: ");
		int quantidade = sc.nextInt();

		double calculo = 0;

		if (codigo == 1) {
			calculo = quantidade * 4.00;
		} else if (codigo == 2) {
			calculo = quantidade * 4.50;
		} else if (codigo == 3) {
			calculo = quantidade * 5.00;
		} else if (codigo == 4) {
			calculo = quantidade * 2.00;
		} else if (codigo == 5) {
			calculo = quantidade * 1.50;
		} else {
			System.out.println("Código invälido");
		}

		System.out.printf("Total: R$ %.2f%n", calculo);

		sc.close();
	}

}
