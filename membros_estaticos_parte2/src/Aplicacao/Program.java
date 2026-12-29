package Aplicacao;
import util.Calcular;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in); 
		Calcular calc = new Calcular();

		System.out.print("Entre com o valor do raio: ");
		double raio = sc.nextDouble();

		double c = calc.circunferencia(raio);
		double v = calc.volume(raio);

		System.out.printf("Circunferência: %.2f%n", c);
		System.out.printf("Volume: %.2f%n", v);
		System.out.printf("Valor de PI: %.2f%n", calc.PI);

		sc.close();

	}

}
