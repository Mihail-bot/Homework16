package org.skypro.skyshop.model.service;

import java.util.UUID;

import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import java.util.Optional;
import org.skypro.skyshop.model.basket.UserBasket;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class BasketService {
    // Приватные финальные поля
    private final ProductBasket basket;
    private final StorageService storageService;

    // Конструктор для внедрения зависимостей
    public BasketService(ProductBasket basket, StorageService storageService) {
        this.basket = basket;
        this.storageService = storageService;
    }

    // Метод добавления товара в корзину
    public void addToBasket(UUID productId) {
        Optional<Product> product = storageService.getProductById(productId); // Проверяем наличие товара

        if (!product.isPresent()) { // Если такого товара нет
            throw new IllegalArgumentException("Продукт с указанным ID не найден");
        }

        basket.addProduct(productId); // Добавляем товар в корзину
    }

    // Метод отображения корзины пользователю
    public UserBasket getUserBasket() {
        return buildUserBasket(); // Создаем объект корзины для пользователя
    }

    // Внутренний метод построения корзины для пользователя
    private UserBasket buildUserBasket() {
        var itemsStream = basket.getProducts().entrySet().stream()
                .map(entry -> {
                    UUID productId = entry.getKey();
                    int quantity = entry.getValue();

                    Optional<Product> optProduct = storageService.getProductById(productId);

                    return optProduct.map(product -> new BasketItem(product, quantity))
                            .orElseThrow(() -> new RuntimeException("Ошибка загрузки продукта"));
                });

        double totalCost = itemsStream.mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();

        return new UserBasket(itemsStream.toList(), totalCost);
    }
}
