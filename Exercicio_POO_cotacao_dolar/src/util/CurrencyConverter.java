package util;


public class CurrencyConverter {
	public double precoDolar;
	public double real;
	public int IOF = 6;

	public double Converter() {
		double valor = (precoDolar*real);
		double result = valor +(valor * IOF)/100;

		return  result;
	}
	
	public String toString() {
		return String.format("Valor a ser pago em reais = %.2f%n", Converter());
	}
}

