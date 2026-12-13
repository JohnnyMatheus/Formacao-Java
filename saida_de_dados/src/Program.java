import java.util.Locale;

public class Program {
	public static void main(String[] args) {

		System.out.println("Bom dia");

		int y = 32;
		System.out.println(y);

		double x = 10.35784;
		System.out.println(x);

		System.out.println("Imprimir formatado");
		System.out.printf("%.2f%n", x);

		System.out.println("Imprimir com 4 casas decimais");
		System.out.printf("%.4f%n", x);

		Locale.setDefault(Locale.US);
		System.out.printf("%.4f%n", x);

		/* Concatenacão*/

		System.out.println("Resultado = " + x + "Metros");
		System.out.printf("Resultado = %.2f metros%n",x);
		
		System.out.println();
		System.out.println();
		
		
		String nome = "Johnny";
		int idade = 32;
		double renda = 200000;
		System.out.printf("%s tem %d anos e ganha R$ %.2f reais%n",nome,idade,renda);
			
		}
		

	}


