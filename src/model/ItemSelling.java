package model;

public class ItemSelling {
	private Product product;
	private int amount;
	
	public ItemSelling(Product product, int amount) {
		this.product = product;
		this.amount = amount;
	}

	public Product getProduct() {
		return product;
	}

	public int getAmount() {
		return amount;
	}
	
	public double subTotal() {
		return product.getProductPrice() * amount;
	}
}
