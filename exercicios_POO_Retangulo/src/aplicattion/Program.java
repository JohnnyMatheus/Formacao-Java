package aplicattion;

import java.util.Locale;
import java.util.Scanner;

import entities.Retangulo;

public class Program {

	public static void main(String[] args) {
			// TODO Auto-generated method stub
		
		/*Fazer um programa para ler os valores da largura e altura de um retangulo.
		 *Em seguida, mostrar na tela o valor de sua area, perimetro e diagonal.Usar 
		 *uma classe.
		 * */
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Retangulo retangulo = new Retangulo(); 
		
		System.out.println("Entre com a largura e a altura do Retangulo:");
		retangulo.largura = sc.nextDouble();
		retangulo.altura = sc.nextDouble();
		
		System.out.println(retangulo);
		
		
		
		

	}

}
