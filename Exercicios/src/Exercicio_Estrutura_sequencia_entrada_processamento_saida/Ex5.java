package Exercicio_Estrutura_sequencia_entrada_processamento_saida;
import java.util.Scanner;
import java.util.Locale;
public class Ex5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada peça 1, o
		//código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago.
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int codPeca1,codPeca2,numPecas1, numPecas2;
		double valorUnitarioPeca1, valorUnitarioPeca2, valor;
		
		System.out.println("Peca 1");
		codPeca1 = sc.nextInt();
		numPecas1 =sc.nextInt();
		valorUnitarioPeca1 =sc.nextDouble();
		
		System.out.println("Peca 2");
		codPeca2 = sc.nextInt();
		numPecas2 =sc.nextInt();
		valorUnitarioPeca2 =sc.nextDouble();
		
		valor = (valorUnitarioPeca1 * numPecas1) + (valorUnitarioPeca2 * numPecas2);
		System.out.printf("VALOR A PAGAR: R$ %.2f",valor);
		

	}

}
