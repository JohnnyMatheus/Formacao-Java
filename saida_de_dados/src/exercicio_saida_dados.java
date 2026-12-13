import java.util.Locale;

public class exercicio_saida_dados {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String produto1 = "Computador";
		String produto2 = "Mesa de escritório";
		
		int idade = 32;
		int codigo = 5290;
		char genero = 'M';
		
		double preco1 = 2100.0;
		double preco2 = 650.50;
		double medida = 53.234567;
		
		System.out.println("Produtos: ");
		System.out.printf("%s, com valor de R$ %.2f%n",produto1,preco1);
		System.out.printf("%s,com valor de R$ %.2f%n",produto2,preco2);
		System.out.println();
		
		System.out.printf("Registro: %d anos de idade, código %d e gênero: %s%n",idade, codigo,genero);
		System.out.println();
		
		System.out.printf("Medir com oito casas decimais: %.8f%n", medida);
		System.out.printf("Arredondado para (três casas decimais): %.3f%n", medida);
		Locale.setDefault(Locale.US);
		System.out.printf("Ponto decimal (padrão dos EUA): %.3f%n", medida);
		
		
		
				
	}

}
