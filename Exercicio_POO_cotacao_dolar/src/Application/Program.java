package Application;
import java.util.Scanner;

import util.CurrencyConverter;

import java.util.Locale;
public class Program {
	/*Faca um programa para ler a cotacao do dólar, e depois um valor de dolares a ser comprado por uma pessoa em reais.
	 *Informar quantos reais a pessoa vai pagar pelos dólares, considerando ainda que a pessoa tera que pagar 6% de IOF 
	 *sobre o valor em dolar.Criar uma classe CurrencyConverter para ser responsavel pelos calculos.
	 */
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		CurrencyConverter conversor = new CurrencyConverter();
		
		System.out.print("Qual o valor do dólar? ");
		conversor.precoDolar = sc.nextDouble();
		System.out.print("Quantos dolares dejeja comprar? ");
		conversor.real = sc.nextDouble();
		
		System.out.println(conversor.toString());
		
		
	}

}
