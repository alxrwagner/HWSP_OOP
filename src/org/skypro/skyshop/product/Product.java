package org.skypro.skyshop.product;

import org.skypro.skyshop.description.Article;
import org.skypro.skyshop.service.Searchable;

import java.util.Comparator;
import java.util.Objects;

public abstract class Product implements Searchable {
    private final String title;
    protected boolean isSpecial;

    public Product(String title ) {
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        this.title = title;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getSearchTerm() {
        return getTitle();
    }

    @Override
    public String getTypeContent() {
        return "PRODUCT";
    }

    public abstract int getPrice();

    public abstract boolean getIsSpecial();

    @Override
    public String toString() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(title, product.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

}
