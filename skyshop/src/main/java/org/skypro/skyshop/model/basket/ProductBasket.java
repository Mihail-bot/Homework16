package org.skypro.skyshop.model.basket;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ProductBasket {

    private final Map<UUID, Integer> products = new ConcurrentHashMap<>();


    public void addProduct(UUID productId) {
        this.products.merge(productId, 1, Integer::sum);
    }


    public Map<UUID, Integer> getProducts() {
        return Collections.unmodifiableMap(this.products);
    }



}
