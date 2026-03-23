package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public List<Searchable> getAllSearchableItems() {
        List<Searchable> allItems = new ArrayList<>();
        // Получаем все продукты
        List<Searchable> products = getProducts();
        // Получаем все статьи
        List<Searchable> articles = getArticles();
        // Объединяем коллекции: сначала добавляем все продукты, затем все статьи
        allItems.addAll(products);
        allItems.addAll(articles);
        return allItems;
    }

    public List<SearchResult> search(String query) {
        // Проверяем, что запрос не null и не пустой
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        // Получаем все объекты для поиска из StorageService
        List<Searchable> searchableItems = getAllSearchableItems();
        // Используем Stream API для фильтрации и преобразования
        return searchableItems.stream()
                // Фильтруем объекты
                .filter(item -> item.searchTerm().toLowerCase().contains(query.toLowerCase()))
                // Преобразуем каждый Searchable объект в SearchResult
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }

    private List<Searchable> getProducts() {
        return new ArrayList<>(storageService.getAllProducts());
    }

    private List<Searchable> getArticles() {
        return new ArrayList<>(storageService.getAllArticles());
    }
}