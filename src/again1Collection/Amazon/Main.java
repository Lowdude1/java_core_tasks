package again1Collection.Amazon;

import java.util.List;

import static again1Collection.Amazon.Category.CLOTHING;
import static again1Collection.Amazon.Category.ELECTRONICS;
import static again1Collection.Amazon.Category.FOOD;
import static again1Collection.Amazon.Category.OTHER;

public class Main {
    public static void main(String[] args) {
        ProductManager.addProduct( FOOD, "Банан");
        ProductManager.addProduct(ELECTRONICS, "Телефон");
        ProductManager.addProduct(OTHER, "Другое");
        ProductManager.addProduct(CLOTHING, "оавпгк");

        List<Product> productList = ProductManager.findByCategory(FOOD);
        System.out.println("\nПоиск товара:");
        for (Product product : productList) {
            System.out.println("Найден товар: " + product);
        }

        System.out.println("\nУдаляем товар");
        ProductManager.removeProduct(OTHER, "Другое");

        System.out.println("\nАктуальный список:");
        ProductManager.printAllProducts();
    }
}
