package Exercicio_Estrutura_sequencia_entrada_processamento_saida;
import java.util.Scanner;
public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números com uma
		//mensagem explicativa, conforme exemplos.
		
		Scanner sc = new Scanner(System.in);
		
		int valor1, valor2, soma;
		
		valor1 = sc.nextInt();
		valor2 = sc.nextInt();
		soma = valor1 +valor2;
		
		System.out.println("SOMA = "+soma);
		
		sc.close();

	}

}
