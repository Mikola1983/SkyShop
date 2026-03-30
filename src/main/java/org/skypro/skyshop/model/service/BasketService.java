package org.skypro.skyshop.model.service;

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
        Optional<Product> productOptional = storageService.getProductById(id);
        if (productOptional.isEmpty()) {
            throw new IllegalArgumentException("Товар с ID " + id + " не найден");
        }
        System.out.println("Товар найден: " + productOptional.get().getTitle());
        basket.addProduct(id);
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
                    Optional<Product> productOptional = storageService.getProductById(productId);
                    Product product = productOptional.orElseThrow(
                            () -> new IllegalArgumentException("Продукт с ID " + productId + " отсутствует в хранилище")
                    );
                    return new BasketItem(product, quantity);
                })
                .collect(Collectors.toList());
        return new UserBasket(basketItems);
    }
}