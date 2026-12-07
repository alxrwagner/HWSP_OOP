package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    private Map<String, List<Product>> products;

    public ProductBasket() {
        this.products = new HashMap<>() {
        };
    }

    //Добавление продукта в корзину
    public void addProduct(Product product) {
        products.computeIfAbsent(product.getTitle(), k -> new ArrayList<>()).add(product);
    }

    //Подсчет стоимости всех продуктов в корзине
    public int totalCost() {
        int totalCost = 0;
        if (products.isEmpty()) {
            System.out.println("в корзине пусто");
        } else {
            totalCost = products.values().stream().flatMap(Collection::stream)
                    .filter(Objects::nonNull)
                    .mapToInt(Product::getPrice).sum();
        }
        return totalCost;
    }

    //Проверка наличия продукта в корзине по его названию
    public boolean checkProductByTitle(String title) {
        boolean isProductInCart = false;
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            isProductInCart = products.values().stream().flatMap(Collection::stream)
                    .anyMatch(products1 -> products1.getTitle().equals(title));
        }
        return isProductInCart;
    }

    //Очистка корзины
    public void clearBasket() {
        products.clear();
    }

    //Удаление продукта по названию
    public List<Product> deleteProductByTitle(String title) {
        List<Product> deletedProducts = products.entrySet().stream()
                .filter(entry -> entry.getKey().equals(title))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElse(new ArrayList<>());

        if (deletedProducts.isEmpty()) {
            System.out.println("Список пуст");
        }
        return deletedProducts;
    }

    //Печать содержимого корзины с несколькими товарами
    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
        } else {
            products.values().forEach(System.out::println);
            System.out.println("Итого: " + totalCost() +
                    " \nСпециальных товаров: " + getSpecialCount());
        }

    }

    private long getSpecialCount(){
         return products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::getIsSpecial).count();
    }
}
