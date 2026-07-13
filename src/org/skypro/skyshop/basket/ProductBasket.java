package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductBasket {
    private final Map<String, List<Product>> productsByName = new HashMap<>();

    public void addProduct(Product product) {
        String name = product.getName();
        productsByName.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
    }

    public int getTotalCost() {
        return productsByName.values().stream()
            .flatMap(List::stream)
            .mapToInt(Product::getPrice)
            .sum();
    }

    public void printBasket() {
        if (productsByName.values().stream().allMatch(List::isEmpty)) {
            System.out.println("в корзине пусто");
            return;
        }
        productsByName.values().stream()
            .flatMap(List::stream)
            .forEach(System.out::println);
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + getSpecialCount());
    }

    private long getSpecialCount() {
        return productsByName.values().stream()
            .flatMap(List::stream)
            .filter(Product::isSpecial)
            .count();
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