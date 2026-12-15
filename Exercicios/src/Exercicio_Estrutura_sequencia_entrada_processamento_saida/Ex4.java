package Exercicio_Estrutura_sequencia_entrada_processamento_saida;

import java.util.Locale;
import java.util.Scanner;

public class Ex4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Fazer um programa que leia o número de um funcionário, seu número de horas
		// trabalhadas, o valor que recebe por
		// hora e calcula o salário desse funcionário. A seguir, mostre o número e o
		// salário do funcionário, com duas casas
		// decimais.
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int numFuncionario, horasTrabalhadas;
		double valorHora, salarioFuncionario;

		numFuncionario = sc.nextInt();
		horasTrabalhadas = sc.nextInt();
		valorHora = sc.nextDouble();

		salarioFuncionario = horasTrabalhadas * valorHora;

		System.out.printf("Número: %d%n", numFuncionario);
		System.out.printf("Salário = R$ %.2f", salarioFuncionario);

	}

}
