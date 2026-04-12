package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    // Вспомогательный метод для создания тестового продукта
    private Product createTestProduct(String title, UUID id) {
        return new Product(title, id) {
            @Override
            public int getPrice() {
                return 0;
            }

            @Override
            public boolean isSpecial() {
                return false;
            }
        };
    }

    // Вспомогательный метод для создания тестовой статьи
    private Article createTestArticle(String title, String content) {
        if (title == null) {
            throw new IllegalArgumentException("Заголовок статьи (titleProduct) не может быть null");
        }
        if (content == null) {
            throw new IllegalArgumentException("Описание статьи (descriptionProduct) не может быть null");
        }
        return new Article(title, content);
    }

    // Тест 1: Поиск в случае отсутствия объектов в StorageService
    @Test
    void search_WhenStorageIsEmpty_ShouldReturnEmptyList() {
        // Мок StorageService возвращает пустые коллекции
        when(storageService.getAllProducts()).thenReturn(Collections.emptyList());
        when(storageService.getAllArticles()).thenReturn(Collections.emptyList());
        // Выполняем поиск с любым запросом
        List<SearchResult> results = searchService.search("any query");
        // Результат должен быть пустым
        assertThat(results).isEmpty();
    }

    //Тест 2: Поиск в случае, если объекты есть, но нет подходящего результата
    @Test
    void search_WhenNoMatchingItems_ShouldReturnEmptyList() {
        // Создаём тестовые объекты
        Product product = createTestProduct("TestProduct", UUID.randomUUID());
        Article article = createTestArticle("TestArticle", "Test content");
        // Возвращаем объекты, но они не подходят под запрос
        when(storageService.getAllProducts()).thenReturn(List.of(product));
        when(storageService.getAllArticles()).thenReturn(List.of(article));
        // Ищем по запросу, который не совпадает ни с одним объектом
        List<SearchResult> results = searchService.search("NonMatchingQuery");
        // Результат должен быть пустым
        assertThat(results).isEmpty();
    }

    // Тест 3: Поиск, когда есть подходящий объект
    @Test
    void search_WhenMatchingItemExists_ShouldReturnSingleResult() {
        // Создаём продукт с именем "TestProduct"
        UUID productId = UUID.randomUUID();
        Product matchingProduct = createTestProduct("TestProduct", productId);
        // Возвращаем этот продукт
        when(storageService.getAllProducts()).thenReturn(List.of(matchingProduct));
        when(storageService.getAllArticles()).thenReturn(Collections.emptyList());
        // Ищем по части имени "Test"
        List<SearchResult> results = searchService.search("Test");
        // Должен быть один результат
        assertThat(results)
                .hasSize(1)
                .first()
                .extracting(SearchResult::getName)
                .isEqualTo("TestProduct");
    }

    // Дополнительный тест 4: Поиск с пустым запросом
    @Test
    void search_WithEmptyQuery_ShouldReturnEmptyList() {
        // Любые данные в хранилище (они не должны учитываться)
        Product product = createTestProduct("TestProduct", UUID.randomUUID());
        when(storageService.getAllProducts()).thenReturn(List.of(product));
        // Поиск с пустым запросом
        List<SearchResult> results1 = searchService.search("");
        List<SearchResult> results2 = searchService.search(null);
        // Оба запроса должны вернуть пустой список
        assertThat(results1).isEmpty();
        assertThat(results2).isEmpty();
    }

    // Дополнительный тест 5: Поиск находит и продукт, и статью
    @Test
    void search_ShouldFindBothProductAndArticle() {
        // Два объекта с общим ключевым словом
        Product product = createTestProduct("Game Console", UUID.randomUUID());
        Article article = createTestArticle("Game Review", "Review of latest games");
        when(storageService.getAllProducts()).thenReturn(List.of(product));
        when(storageService.getAllArticles()).thenReturn(List.of(article));
        // Ищем по слову "Game"
        List<SearchResult> results = searchService.search("Game");
        // Найдены оба объекта
        assertThat(results)
                .hasSize(2)
                .extracting(SearchResult::getName)
                .containsExactlyInAnyOrder("Game Console", "Game Review");
    }
}