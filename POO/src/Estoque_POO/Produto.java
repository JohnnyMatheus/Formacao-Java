package Estoque_POO;

public class Produto {
	public String Nome;
	public double Preco;
	public int Quantidade;
	
	public double ValorTotalEstoque() {
		return Preco * Quantidade;
	}
	
	public void AddProdutos(int qtd) {
		this.Quantidade = Quantidade +qtd;
	}
	
	public void RemoverProduto(int qtd) {
		this.Quantidade -= qtd;
	}
	
	
	public String toString() {
		return Nome 
				+", $ "
				+ String.format("%.2f", Preco)
				+ ", "
				+ Quantidade 
				+" unidades, Total: " 
				+String.format("%.2f" ,ValorTotalEstoque());
	}
	

}
