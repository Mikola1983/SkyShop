package org.skypro.skyshop.model.product.simpleProduct;

import org.skypro.skyshop.model.product.Product;

import java.util.UUID;

public class SimpleProduct extends Product {

    private int price;

    public SimpleProduct(String title, int price, UUID id) {
        super(title, id);
        // Проверка корректности ввода цены продукта
        if (price <= 0) {
            throw new IllegalArgumentException(title + " Цена должна быть больше 0!");
        } else {
            this.price = price;
        }
    }

    @Override
    public String getTitle() {
        return super.getTitle();
    }
    public int getPrice() {
        return price;
    }
    public String toString() {
        return getTitle() + ": " + price;
    }
    public boolean isSpecial() {
        return false;
    }
}
