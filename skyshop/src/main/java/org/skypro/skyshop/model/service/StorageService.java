package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.DiscountProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.springframework.stereotype.Service;

import javax.persistence.Tuple;
import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> productStorage;
    private final Map<UUID, Article> articleStorage;

    public StorageService() {
        this.productStorage = new HashMap<>();
        this.articleStorage = new HashMap<>();
        putTestData();
    }

    public Map<UUID, Product> getProductStorage() {
        return productStorage;
    }

    public Map<UUID, Article> getArticleStorage() {
        return articleStorage;
    }

    public Optional<Product> getProductById(UUID id) throws NoSuchProductException {
        if (!productStorage.containsKey(id)) {
            throw new NoSuchProductException("Продукт с таким ID (" + id + ") отсутствует");
        }

        return Optional.ofNullable(productStorage.get(id));
    }


    public void putTestData(){


        Product orange = new DiscountProduct(UUID.randomUUID(),"Orange", 100, 10, 100);
        Product banana = new SimpleProduct(UUID.randomUUID(),"Banana", 90);
        Product potato = new SimpleProduct(UUID.randomUUID(),"Potato", 80);
        Product tomato = new FixPriceProduct(UUID.randomUUID(),"Tomato",150);
        Product apple = new SimpleProduct(UUID.randomUUID(),"Apple", 50);


        productStorage.put(orange.getId(),orange);
        productStorage.put(banana.getId(),banana);
        productStorage.put(potato.getId(),potato);
        productStorage.put(tomato.getId(),tomato);
        productStorage.put(apple.getId(),apple);

        Article superOrange = new Article("SuperOrange", "100gghhghhhjhffgfg fgfggf ff",UUID.randomUUID());
        Article superBanana = new Article("SuperBanana", " Banana hghhhjhffgfg fgfggf ff",UUID.randomUUID());
        Article superPotato = new Article("SuperPotato", "100gghhghhhjhffgfg fgfggf ff",UUID.randomUUID());
        Article superTomato = new Article("SuperTomato", "100gghhghhhjhffgfg fgfggf ff",UUID.randomUUID());
        Article superApple = new Article("SuperApple", "100gghhghhhjhffgfg fgfggf ff",UUID.randomUUID());

        articleStorage.put(superOrange.getId(),superOrange);
        articleStorage.put(superBanana.getId(),superBanana);
        articleStorage.put(superPotato.getId(),superPotato);
        articleStorage.put(superTomato.getId(),superTomato);
        articleStorage.put(superApple.getId(),superApple);




    }

    public Collection<Product> getAllProducts() {
        return productStorage.values();
    }

    public Collection<Article> getAllArticles() {
        return articleStorage.values();
    }

    public Object findById(String s) {
        return null;
    }
}
