package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {

    String searchTerm();

    String contentType();

    UUID getId();

    default String getStringRepresentation() {
        return "Имя: " + searchTerm() + "Тип: " + contentType();
    }

    String getTitle();

}
