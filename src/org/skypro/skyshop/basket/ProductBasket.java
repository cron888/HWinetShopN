package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductBasket {
    private final Map<String, List<Product>> productsByName = new HashMap<>();

    public void addProduct(Product product) {
        String name = product.getName();
        productsByName.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
    }

    public int getTotalCost() {
        int total = 0;
        for (List<Product> productList : productsByName.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }
        return total;
    }

    public void printBasket() {
        boolean isEmpty = true;
        for (List<Product> productList : productsByName.values()) {
            if (!productList.isEmpty()) {
                isEmpty = false;
                break;
            }
        }
        if (isEmpty) {
            System.out.println("в корзине пусто");
            return;
        }
        int specialCount = 0;
        for (List<Product> productList : productsByName.values()) {
            for (Product product : productList) {
                System.out.println(product.toString());
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    public boolean containsProduct(String name) {
        return productsByName.containsKey(name);
    }

    public void clear() {
        productsByName.clear();
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removedProducts = productsByName.remove(name);
        if (removedProducts == null) {
            return new ArrayList<>();
        }
        return removedProducts;
    }
}