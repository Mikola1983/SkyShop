package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BasketService {

    private final ProductBasket basket;
    private final StorageService storageService;

    public BasketService(ProductBasket basket, StorageService storageService) {
        this.basket = basket;
        this.storageService = storageService;
    }

    // Добавление товара в корзину
    public void addProductToBasket(UUID id) {
        try {
            Product product = storageService.getProductById(id);
            System.out.println("Товар найден: " + product.getTitle());
            basket.addProduct(id);
        } catch (NoSuchProductException e) {
            throw new IllegalArgumentException("Товар с ID " + id + " не найден", e);
        }
    }

    // текущее состояние корзины
    public Map<UUID, Integer> getCurrentBasket() {
        return basket.getProducts();
    }

    // корзина с товарами и общей стоимостью
    public UserBasket getUserBasket() {
        Map<UUID, Integer> basketMap = basket.getProducts();
        List<BasketItem> basketItems = basketMap.entrySet().stream()
                .map(entry -> {
                    UUID productId = entry.getKey();
                    int quantity = entry.getValue();
                    try {
                        Product product = storageService.getProductById(productId);
                        return new BasketItem(product, quantity);
                    } catch (NoSuchProductException e) {
                        throw new RuntimeException("Продукт с ID " + productId + " отсутствует в хранилище", e);
                    }
                })
                .collect(Collectors.toList());
        return new UserBasket(basketItems);
    }
}