package Application;

import java.util.Scanner;

import util.Calculator;

import java.util.Locale;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Entre com o valor do raio: ");
		double raio = sc.nextDouble();

		double c = Calculator.cincumference(raio);
		double v = Calculator.volume(raio);

		System.out.printf("Circunferência: %.2f%n", c);
		System.out.printf("Volume: %.2f%n", v);
		System.out.printf("Valor de PI: %.2f%n", Calculator.PI);

		sc.close();
	}

}
