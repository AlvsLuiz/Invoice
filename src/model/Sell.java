package model;

import java.util.ArrayList;
import java.util.List;

public class Sell {
	private List<ItemSelling> itemList = new ArrayList<>();
	
	public void addItem(Product product, int amount) {
		itemList.add(new ItemSelling(product, amount));
	}
	
	public boolean removeItem(Product product) {
	    for (ItemSelling removableProduct : itemList) {
	        if (removableProduct.getProduct().equals(product)) {
	            itemList.remove(removableProduct);
	            return true;
	        }
	    }
	    return false;
	}
	
	public List<ItemSelling> getItensList(){
		return itemList;
	}
	
	public double finalPrice() {
		double total = 0;
		for (ItemSelling itens: itemList)
				total += itens.subTotal();
		
		return total;
	}

}
