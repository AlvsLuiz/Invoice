package view;

import controller.SellController;
import model.Product;

public class Main {
    public static void main(String[] args) {
        SellController controller = new SellController();

        Product arroz = new Product("Arroz", 10.0);
        Product feijao = new Product("Feijão", 8.5);
        Product carne = new Product("Carne", 25.0);

        controller.addItem(arroz, 2);
        controller.addItem(feijao, 1);
        controller.addItem(carne, 3);

        controller.removeItem(feijao);

        controller.printingInvoice();
    }
}
