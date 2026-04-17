package again1Collection.Amazon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ProductManager {
    private static int currentId = 1;

    private static Set<Product> products = new HashSet<>();

    public static void addProduct(Category category, String name) {
        for (Product product : products) {
            if (product.getName().equals(name) && product.getCategory().equals(category)) {
                System.out.println("Товар с таким именем уже существует в категории " + category);
                return;
            }
        }
        Product product = new Product(currentId++, name, category);
        products.add(product);
        System.out.println("Добавлен товар: " + product);
    }

    public static void removeProduct(Category category, String name) {
        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equals(name) && product.getCategory().equals(category)) {
                iterator.remove();
                System.out.println("Удалён товар " + product);
                return;
            }
        }
        System.out.println("Товар не найден");
    }

    public static List<Product> findByCategory(Category category) {
        List<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getCategory().equals(category)) {
                result.add(product);
            }
        }
        return result;
    }

    public static Map<Category, List<Product>> groupProductsByCategory() {
        Map<Category, List<Product>> map = new HashMap<>();
        for (Product product : products) {
            Category category = product.getCategory();
            if (map.containsKey(category)) {
                map.get(category).add(product);
            }
            else {
                List<Product> productList = new ArrayList<>();
                productList.add(product);
                map.put(category, productList);
            }
        }
        return map;
    }

    public static void printAllProducts() {
        Map<Category, List<Product>> groupedMap = groupProductsByCategory();

        for (Map.Entry<Category, List<Product>> entry : groupedMap.entrySet()) {
            System.out.println("\nКатегория: " + entry.getKey());
            System.out.println("Продукты:");
            for (Product product : entry.getValue()) {
                System.out.println(product.getName());
            }
        }
    }
}
