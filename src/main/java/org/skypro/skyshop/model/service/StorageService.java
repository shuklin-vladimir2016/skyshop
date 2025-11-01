package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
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
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        products = new HashMap<>();
        articles = new HashMap<>();
        fillStorage();
    }

    public Map<UUID, Product> getProducts() {
        return products;
    }

    public Map<UUID, Article> getArticles() {
        return articles;
    }

    private void fillStorage() {
        Product apple = new SimpleProduct(UUID.randomUUID(),"Apple", 50);
        Article articleApple = new Article(UUID.randomUUID(),apple.getName() + " article", "delicious apple");
        products.put(apple.getId(), apple);
        articles.put(articleApple.getId(), articleApple);

        Product pen = new FixPriceProduct("Pen", UUID.randomUUID());
        Article articlePen = new Article(UUID.randomUUID(),pen.getName() + " article", "beautiful pen");
        products.put(pen.getId(), pen);
        articles.put(articlePen.getId(), articlePen);

        Product orange = new SimpleProduct(UUID.randomUUID(),"Orange", 70);
        Article articleOrange = new Article(UUID.randomUUID(),orange.getName() + " article", "delicious orange");
        products.put(orange.getId(), orange);
        articles.put(articleOrange.getId(), articleOrange);

        Product lamp = new DiscountedProduct(UUID.randomUUID(),"Lamp", 520, 25);
        Article articleLamp = new Article(UUID.randomUUID(),lamp.getName() + " article", "light lamp");
        products.put(lamp.getId(), lamp);
        articles.put(articleLamp.getId(), articleLamp);

        Product fish = new DiscountedProduct(UUID.randomUUID(),"Fish", 120, 20);
        Article articleFish = new Article(UUID.randomUUID(),fish.getName() + " article", "delicious fish");
        products.put(fish.getId(), fish);
        articles.put(articleFish.getId(), articleFish);

        Product meat = new SimpleProduct(UUID.randomUUID(),"Meat", 220);
        Article articleMeat = new Article(UUID.randomUUID(),meat.getName() + " article", "delicious meat");
        products.put(meat.getId(), meat);
        articles.put(articleMeat.getId(), articleMeat);
    }

    public ArrayList<Searchable> searchable() {
        return Stream.concat(products.values().stream(),
                articles.values().stream()).collect(Collectors.toCollection(ArrayList<Searchable>::new));
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}
