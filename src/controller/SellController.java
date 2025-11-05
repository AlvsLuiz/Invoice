package controller;

import model.Product;
import model.Sell;
import view.console.Invoice;

public class SellController {
	private Sell sell;
	private Invoice invoice ;
	
	public SellController() {
		this.sell = new Sell();
		this.invoice = new Invoice();
	}
	
	public void newSale() {
		this.sell = new Sell();
		System.out.println(" New Sale started \n");
	}
	
	public void addItem(Product product, int Amount) {
		sell.addItem(product, Amount);
		System.out.println(" New item added \n");
	}
	
	public void removeItem(Product product) {
		sell.removeItem(product);
		System.out.println(" Item Removed \n");
	}
	
	public double totalPrice() {
		System.out.println(" Final Price of your purchase\n");
		return sell.finalPrice();
	}
	
	public void printingInvoice() {
		invoice.printInvoice(sell);
	}
	
	
}
