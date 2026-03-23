package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private String title;
    private final UUID id;

    public Product(String title) {
        this.id = UUID.randomUUID();
        // Проверка корректности ввода имени продукта
        if (title.isBlank()) {
            throw new IllegalArgumentException("Не указано название продукта!");
        } else {
            this.title = title;
        }
    }

    public String getTitle() {
        return title;
    }

    public abstract int getPrice();
    public abstract boolean isSpecial();

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    @JsonIgnore
    public String searchTerm() {
        return this.title;
    }

    @Override
    @JsonIgnore
    public String contentType() {
        return "PRODUCT";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return Objects.equals(title, product.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }
}
