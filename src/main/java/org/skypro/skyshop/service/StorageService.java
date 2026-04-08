package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.discountedProduct.DiscountedProduct;
import org.skypro.skyshop.model.product.fixPriceProduct.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.simpleProduct.SimpleProduct;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> productMap;
    private final Map<UUID, Article> articleMap;
    private final Map<UUID, Product> availableProducts;


    public StorageService() {
        this.productMap = new HashMap<>();
        this.articleMap = new HashMap<>();
        this.availableProducts = new HashMap<>();
        initialize();
    }

    private void initialize() {
        // Продукты
        UUID id1 = UUID.randomUUID();
        productMap.put(id1, new SimpleProduct("Книга 'Война и мир'", 100, id1));
        UUID id2 = UUID.randomUUID();
        productMap.put(id2, new DiscountedProduct("Книга 'Алмазный меч'", 200, 50, id2));
        UUID id3 = UUID.randomUUID();
        productMap.put(id3, new FixPriceProduct("Книга 'Ведьмак'", id3));
        UUID id4 = UUID.randomUUID();
        productMap.put(id4, new SimpleProduct("Книга 'Гиперион'", 140, id4));
        UUID id5 = UUID.randomUUID();
        productMap.put(id5, new DiscountedProduct("Настольная игра 'Эверделл'", 130, 40, id5));
        UUID id6 = UUID.randomUUID();
        productMap.put(id6, new SimpleProduct("Настольная игра 'Сумерки империи'", 90, id6));
        // Статьи
        articleMap.put(UUID.randomUUID(), new Article("Настольная игра", "Игра, в которую играют несколько человек"));
        articleMap.put(UUID.randomUUID(), new Article("Книга", "Книги и аудиокниги разных жанров"));
        articleMap.put(UUID.randomUUID(), new Article("Электронная Книга", "Книга - электронная vs бумажная. Какую выбрать?"));
        articleMap.put(UUID.randomUUID(), new Article("Телевизор", "Есть ли видимое преимущество в картинке у телевизоров 8К"));
        articleMap.put(UUID.randomUUID(), new Article("Ноутбук", "Как выбрать игровой ноутбук"));
        availableProducts.putAll(productMap);
    }

    // Получение всех продуктов
    public Collection<Product> getAllProducts() {
        return productMap.values();
    }

    // Получение всех статей
    public Collection<Article> getAllArticles() {
        return articleMap.values();
    }

    // добавление продукта в корзину
    public Product getProductById(UUID id) {
        Product product = availableProducts.get(id);
        if (product == null) {
            throw new NoSuchProductException("Товар с ID " + id + " не найден в хранилище");
        }
        return product;
    }

}
