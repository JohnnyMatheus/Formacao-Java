package Exercicio_Estrutura_Condicional;

import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem
		// "Sao Multiplos" ou "Nao sao
		// Multiplos", indicando se os valores lidos são múltiplos entre si. Atenção: os
		// números devem poder ser digitados em
		// ordem crescente ou decrescente.

		Scanner sc = new Scanner(System.in);

		int A = sc.nextInt();
		int B = sc.nextInt();

		if (A % B == 0 || B % A == 0) {
			IO.print("São múltiplos");
		}else {
			
			IO.print("Não são multiplos");
		}
		
		sc.close();
		

	}

}
