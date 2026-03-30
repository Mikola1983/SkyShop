package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
@SessionScope
public class ProductBasket {

    private final Map<UUID, Integer> products = new HashMap<>();
    // Добавление продукта. Если продукт уже есть увеличивает количество
    public void addProduct(UUID productId) {
        if (products.containsKey(productId)) {
            products.put(productId, products.get(productId) + 1);
        } else {
            products.put(productId, 1);
        }
    }

    // копия корзины
    public Map<UUID, Integer> getProducts() {
        return Collections.unmodifiableMap(products);
    }
}
