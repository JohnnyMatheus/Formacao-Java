package aplicacao;

import java.util.Locale;
import java.util.Scanner;

import entidade.Funcionario;

public class Programa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * Fazer um programa para ler os dados de um funcioário(nome, salário e
		 * imposto). Em seguida mostrar os dados do funcioário(nome e salario liquido).
		 * Em seguida, aumentar o slario do funcionario com base em uma porcentagem
		 * dada(somente o salario bruto é afetado pela porcentagem) e mostrar novamente
		 * os dados do funcionario. Use a classe_
		 */

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Funcionario funcionario = new Funcionario();
		
		System.out.print("Nome: ");
		funcionario.nome = sc.nextLine();
		System.out.print("Salário Bruto: ");
		funcionario.salarioBruto = sc.nextDouble();
		System.out.print("Imposto: ");
		funcionario.imposto = sc.nextDouble();
		
		System.out.println("Funcionario: " + funcionario.toString());
		
		System.out.print("Qual porcentagem de aumento salaria?: ");
		double porcentagem = sc.nextDouble();
		funcionario.incrementoSalariod(porcentagem);
		
		System.out.println("Dados do Funcionario atualizado: " + funcionario.toString());
		
		
		
	}

}
