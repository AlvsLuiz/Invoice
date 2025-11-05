package view.console;

import model.ItemSelling;
import model.Sell;

public class Invoice{
	
	public void printInvoice(Sell sell) {
		System.out.println(" --------- Nota --------- \n");
		
		for (ItemSelling itens : sell.getItensList()) {
            System.out.printf("%-10s Qtd: %d  Preço: %.2f  Subtotal: %.2f%n",
                    itens.getProduct().getProductName(),
                    itens.getAmount(),
                    itens.getProduct().getProductPrice(),
                    itens.subTotal());
        }
        System.out.println("-------------------------");
        System.out.println("TOTAL: " + sell.finalPrice());
    }
	
}

