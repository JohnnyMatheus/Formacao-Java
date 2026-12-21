package Estoque_POO;
import java.util.Scanner;
import java.util.Locale;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Produto produto = new Produto();
		
		System.out.print("Nome do produto: ");
		produto.Nome = sc.nextLine();
		System.out.print("Preco do produto: ");
		produto.Preco = sc.nextDouble();
		System.out.print("Quantidade: ");
		produto.Quantidade = sc.nextInt();
		
		System.out.printf("Dados do produto: %s, R$ %.2f, %d unidades ,Total: %.2f%n",produto.Nome,produto.Preco,produto.Quantidade,produto.ValorTotalEstoque());
		
		System.out.print("Entre com a quantidade que deseja adicionar no estoque: ");
		int qtd = sc.nextInt();
		produto.AddProdutos(qtd);
		
		System.out.printf("Dados atualizados: %s, R$ %.2f, %d unidades ,Total: %.2f%n",produto.Nome,produto.Preco,produto.Quantidade,produto.ValorTotalEstoque());
		
		
		System.out.print("Entre com a quantidade que deseja remover do estoque: ");
		qtd = sc.nextInt();
		produto.RemoverProduto(qtd);
		System.out.printf("Dados atualizados: %s, R$ %.2f, %d unidades ,Total: %.2f%n",produto.Nome,produto.Preco,produto.Quantidade,produto.ValorTotalEstoque());

	}

}
