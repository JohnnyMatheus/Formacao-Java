package Exercicio_Estrutura_sequencia_entrada_processamento_saida;

import java.util.Locale;
import java.util.Scanner;

public class Ex6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Fazer um programa que leia três valores com ponto flutuante de dupla
		// precisão: A, B e C. Em seguida, calcule e
		// mostre:
		// a) a área do triângulo retângulo que tem A por base e C por altura.
		// b) a área do círculo de raio C. (pi = 3.14159)
		// c) a área do trapézio que tem A e B por bases e C por altura.
		// d) a área do quadrado que tem lado B.
		// e) a área do retângulo que tem lados A e B.

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double A, B, C;
		A = sc.nextDouble();
		B = sc.nextDouble();
		C = sc.nextDouble();
		System.out.printf("TRIANGULO: %.3f%n", (A * C));
		System.out.printf("CIRCULO: %.3f%n", Math.PI * Math.pow(C, 2));
		System.out.printf("TRAPEZIO: %.3f%n", (A + B) / C);
		System.out.printf("QUADRADO: %.3f%n", Math.pow(B, 2));
		System.out.printf("RETANGULO: %.3f%n", A * B);
		
		sc.close();

	}

}
