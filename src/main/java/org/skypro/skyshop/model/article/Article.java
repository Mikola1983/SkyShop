package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public final class Article implements Searchable {
    public final String titleProduct;
    public final String descriptionProduct;
    private final UUID id;

    public Article(String titleProduct, String descriptionProduct) {
        this.id = UUID.randomUUID();
        this.titleProduct = titleProduct;
        this.descriptionProduct = descriptionProduct;
    }

    public String getTitle() {
        return titleProduct;
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public String toString() {
        return titleProduct + ":" + descriptionProduct;
    }

    @Override
    @JsonIgnore
    public String searchTerm() {
        return this.titleProduct + " " + this.descriptionProduct;
    }

    @Override
    @JsonIgnore
    public String contentType() {
        return "ARTICLE";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Article article = (Article) obj;
        return Objects.equals(titleProduct, article.titleProduct);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titleProduct);
    }
}
