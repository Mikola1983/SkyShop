package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.discountedProduct.DiscountedProduct;
import org.skypro.skyshop.model.product.fixPriceProduct.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.simpleProduct.SimpleProduct;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class StorageService {
    private final Map<UUID, Product> productMap;
    private final Map<UUID, Article> articleMap;


    public StorageService() {
        this.productMap = new HashMap<>();
        this.articleMap = new HashMap<>();
        initialize();
    }

    private void initialize() {
        // Продукты
        productMap.put(UUID.randomUUID(), new SimpleProduct("Книга 'Война и мир'", 100));
        productMap.put(UUID.randomUUID(), new DiscountedProduct("Книга 'Алмазный меч'", 200, 50));
        productMap.put(UUID.randomUUID(), new FixPriceProduct("Книга 'Ведьмак'"));
        productMap.put(UUID.randomUUID(), new SimpleProduct("Книга 'Гиперион'", 140));
        productMap.put(UUID.randomUUID(), new DiscountedProduct("Настольная игра 'Эверделл'", 130, 40));
        productMap.put(UUID.randomUUID(), new SimpleProduct("Настольная игра 'Сумерки империи'", 90));
        productMap.put(UUID.randomUUID(), new FixPriceProduct("Книга 'Ведьмак '"));
        // Статьи
        articleMap.put(UUID.randomUUID(), new Article("Настольная игра", "Игра, в которую играют несколько человек"));
        articleMap.put(UUID.randomUUID(), new Article("Книга", "Книги и аудиокниги разных жанров"));
        articleMap.put(UUID.randomUUID(), new Article("Электронная Книга", "Книга - электронная vs бумажная. Какую выбрать?"));
        articleMap.put(UUID.randomUUID(), new Article("Телевизор", "Есть ли видимое преимущество в картинке у телевизоров 8К"));
        articleMap.put(UUID.randomUUID(), new Article("Ноутбук", "Как выбрать игровой ноутбук"));
    }

    // Получение всех продуктов
    public Collection<Product> getAllProducts() {
        return productMap.values();
    }

    // Получение всех статей
    public Collection<Article> getAllArticles() {
        return articleMap.values();
    }

}
