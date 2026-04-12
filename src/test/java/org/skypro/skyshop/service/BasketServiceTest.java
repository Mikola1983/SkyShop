package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.basket.UserBasket;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private StorageService storageService;

    @Mock
    private ProductBasket productBasket;

    @InjectMocks
    private BasketService basketService;

    // Вспомогательный метод для создания тестового продукта с ценой
    private Product createTestProduct(int price, UUID id) {
        Product product = mock(Product.class);
        when(product.getPrice()).thenReturn(price);
        when(product.getId()).thenReturn(id);
        return product;
    }

    // Тест 1: Добавление несуществующего товара в корзину приводит к выбросу исключения
    @Test
    void addProduct_WhenProductDoesNotExist_ShouldThrowException() {
        // Несуществующий ID товара
        UUID invalidId = UUID.randomUUID();
        // Настраиваем мок: StorageService не находит товар
        doThrow(NoSuchProductException.class)
                .when(storageService).getProductById(invalidId);
        // When & Then: При добавлении несуществующего товара должно быть выброшено исключение
        assertThatThrownBy(() -> basketService.addProductToBasket(invalidId))
                .isInstanceOf(NoSuchProductException.class);
    }

    // Тест 2: Добавление существующего товара вызывает метод addProduct у мока ProductBasket
    @Test
    void addProduct_WhenProductExists_ShouldCallBasketAddProduct() {
        // Валидный ID и продукт
        UUID validId = UUID.randomUUID();
        Product existingProduct = createTestProduct(100, validId);
        // Настраиваем моки: StorageService возвращает продукт, корзина готова к добавлению
        when(storageService.getProductById(validId)).thenReturn(existingProduct);
        // When: Добавляем существующий товар в корзину
        basketService.addProductToBasket(validId);
        // Then: Проверяем, что метод addProduct был вызван один раз
        verify(productBasket, times(1)).addProduct(validId);
    }

    // Тест 3: getUserBasket возвращает пустую корзину, если ProductBasket пуст
    @Test
    void getUserBasket_WhenBasketIsEmpty_ShouldReturnEmptyBasket() {
        // Мок корзины возвращает пустую мапу
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());
        // When: Получаем корзину пользователя
        UserBasket userBasket = basketService.getUserBasket();
        // Then: Корзина должна быть пустой, общая сумма — 0
        assertThat(userBasket.items()).isEmpty();
        assertThat(userBasket.total()).isZero();
    }

    // Тест 4: getUserBasket возвращает подходящую корзину, если в ProductBasket есть товары
    @Test
    void getUserBasket_WhenBasketHasItems_ShouldReturnCorrectBasket() {
        // В корзине есть товары: 2 экземпляра продукта с ID1 и 1 экземпляр с ID2
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        Map<UUID, Integer> basketItems = new HashMap<>();
        basketItems.put(id1, 2);
        basketItems.put(id2, 1);
        // Продукты с ценами: продукт 1 — 100 руб., продукт 2 — 200 руб.
        Product product1 = createTestProduct(100, id1);
        Product product2 = createTestProduct(200, id2);
        // Настраиваем моки
        when(productBasket.getProducts()).thenReturn(basketItems);
        when(storageService.getProductById(id1)).thenReturn(product1);
        when(storageService.getProductById(id2)).thenReturn(product2);
        // When: Получаем корзину пользователя
        UserBasket userBasket = basketService.getUserBasket();
        // 1. В корзине должны быть оба товара
        assertThat(userBasket.items())
                .hasSize(2);
        // Проверяем наличие первого товара с количеством 2
        assertThat(userBasket.items())
                .anyMatch(item ->
                        item.product().getId().equals(id1) &&
                                item.quantity() == 2
                );
        // Проверяем наличие второго товара с количеством 1
        assertThat(userBasket.items())
                .anyMatch(item ->
                        item.product().getId().equals(id2) &&
                                item.quantity() == 1
                );
        // 2. Общая сумма должна быть: 2×100 + 1×200 = 400
        assertThat(userBasket.total()).isEqualTo(400.0);
    }

    // Тест 5: Добавление одного и того же товара увеличивает количество в корзине
    @Test
    void addProduct_SameProductMultipleTimes_ShouldIncreaseQuantity() {
        // Продукт существует
        UUID productId = UUID.randomUUID();
        Product product = createTestProduct(50, productId);
        when(storageService.getProductById(productId)).thenReturn(product);
        // Добавляем товар три раза
        basketService.addProductToBasket(productId);
        basketService.addProductToBasket(productId);
        basketService.addProductToBasket(productId);
        // Метод addProduct должен быть вызван три раза
        verify(productBasket, times(3)).addProduct(productId);
        // Дополнительно: Проверяем содержимое корзины
        Map<UUID, Integer> currentBasket = productBasket.getProducts();
        assertThat(currentBasket).containsEntry(productId, 3);
    }
}