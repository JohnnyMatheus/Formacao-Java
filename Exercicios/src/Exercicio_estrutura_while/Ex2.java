package Exercicio_estrutura_while;

import java.util.Scanner;

public class Ex2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Escreva um programa para ler as coordenadas (X,Y) de uma quantidade
		// indeterminada de pontos no sistema
		// cartesiano. Para cada ponto escrever o quadrante a que ele pertence. O
		// algoritmo será encerrado quando pelo
		// menos uma de duas coordenadas for NULA (nesta situação sem escrever mensagem
		// alguma).

		Scanner sc = new Scanner(System.in);

		System.out.print("Informe o valor de X: ");
		int X = sc.nextInt();
		System.out.print("Informe o valor de Y: ");
		int Y = sc.nextInt();

		while (X != 0 && Y != 0) {
			if (X > 0 && Y > 0) {
				System.out.println("primeiro");
			} else if (X < 0 && Y > 0) {
				System.out.println("segundo");
			} else if (Y < 0 && Y < 0) {
				System.out.println("terceiro");
			} else {
				System.out.println("quarto");
			}
			Y = sc.nextInt();
			Y = sc.nextInt();
		}

		sc.close();

	}

}
