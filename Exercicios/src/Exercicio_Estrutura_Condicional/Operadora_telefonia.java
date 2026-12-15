package Exercicio_Estrutura_Condicional;

import java.util.Locale;
import java.util.Scanner;

public class Operadora_telefonia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Problema exemplo

		// Uma operadora de telefonia cobra R$ 50.00 por um plano básico que dá direito
		// a 100 minutos de telefone.
		// Cada minuto que exceder a franquia de 100 minutos custa R$ 2.00.
		// Fazer um programa para ler a quantidade de minutos que uma pessoa consumiu,
		// daí mostrar o valor a ser pago.

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double planoBaico = 50.00;

		int minutos = sc.nextInt();
		double valorPagar = 0;
		if (minutos <= 100) {
			System.out.printf("Valor a pagar: R$ %.2f%n", planoBaico);
		} else if (minutos > 100) {
			valorPagar = (minutos - 100) *2.00 + planoBaico;

		}else {
			System.out.println("Opercao invalida");
		}
		System.out.printf("Valor a pagar: %.2f%n",valorPagar);
		

	}

}
