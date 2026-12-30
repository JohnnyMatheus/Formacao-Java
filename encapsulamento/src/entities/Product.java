package entities;

public class Product {
	private String name;
	private double price;
	private int quantity;
	
	public Product() {
		
	}

	public Product(String nome, double price, int quantity) {
		this.name = name;
		this.price = price;
		this.quantity = quantity;

	}

	public Product(String nome, double price) {
		this.name = name;
		this.price = price;
		// posso usar dessa forma ou deixar sem que ele inicia em 0
		// quantity = 0;
		// this.quantity = 0;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	//A quantidade de produto so ira mudar se tiver uma entrada e uma saida 
	public int getQuantity() {
		return quantity;
	}

	 
	
	
	// Metodos
	public double totalValueInStock() {
		return price * quantity;
	}

	public void addProducts(int quantity) {
		this.quantity += quantity;
	}

	public void removeProducts(int quantity) {
		this.quantity -= quantity;
	}

	public String toString() {
		return name + ", $ " + String.format("%.2f", price) + ", " + quantity + " units, Total: $ "

				+ String.format("%.2f", totalValueInStock());
	}
}