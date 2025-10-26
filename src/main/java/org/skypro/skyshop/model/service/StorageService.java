package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class StorageService {

    private final Map<UUID, Product> productStorage;
    private final Map<UUID, Article> articleStorage;
    private final Map<UUID, Product> availableProducts;

    public StorageService() {
        productStorage = new HashMap<>();
        articleStorage = new HashMap<>();
        availableProducts = new HashMap<>();
        initTestData();
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(availableProducts.get(id));
    }

    public Collection<Product> getAllProducts() {
        return Collections.unmodifiableCollection(productStorage.values());
    }

    public Collection<Article> getAllArticles() {
        return Collections.unmodifiableCollection(articleStorage.values());
    }

    public Collection<Searchable> getAllSearchable() {
        return Stream.concat(productStorage.values().stream(),articleStorage.values().stream())
                .collect(Collectors.toList());
    }

    private void initTestData() {
        Product p1 = new SimpleProduct(UUID.randomUUID(), "Клавиатура Logitech", 1500);
        Product p2 = new DiscountedProduct(UUID.randomUUID(), "Мышь Microsoft", 1000, 10);
        Product p3 = new SimpleProduct(UUID.randomUUID(), "Наушники Kingston", 2000);

        productStorage.put(p1.getId(), p1);
        productStorage.put(p2.getId(), p2);
        productStorage.put(p3.getId(), p3);

        Article a1 = new Article(UUID.randomUUID(), "безпроводная клавиатура");
        Article a2 = new Article(UUID.randomUUID(), "игровая мышь");
        Article a3 = new Article(UUID.randomUUID(), "проводные наушники");

        articleStorage.put(a1.getId(), a1);
        articleStorage.put(a2.getId(), a2);
        articleStorage.put(a3.getId(), a3);
    }
}
