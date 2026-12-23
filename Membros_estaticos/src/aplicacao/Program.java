package aplicacao;

import java.util.Locale;
import java.util.Scanner;
import entidade.Circulo;
public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Circulo circulo =  new Circulo();
		
		System.out.print("Informe o valor do raio da circunferencia: ");
		circulo.raio = sc.nextDouble();
		
		
		
	}

}
