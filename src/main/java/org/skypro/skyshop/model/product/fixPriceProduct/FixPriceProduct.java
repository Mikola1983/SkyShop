package org.skypro.skyshop.model.product.fixPriceProduct;

import org.skypro.skyshop.model.product.Product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private final int FIX_PRICE = 100;

    public FixPriceProduct(String title, UUID id) {
        super(title,id);
    }
    @Override
    public String getTitle() {
        return super.getTitle();
    }
    public int getPrice() {
        return FIX_PRICE;
    }
    public String toString() {
        return getTitle() + ": фиксированная цена " + FIX_PRICE;
    }
    public boolean isSpecial() {
        return true;
    }
}