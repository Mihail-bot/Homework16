package org.skypro.skyshop.model.basket;


import org.skypro.skyshop.model.product.Product;
import org.springframework.beans.factory.annotation.Value;

// Немодифицируемый класс для отдельного товара в корзине
//@Value
public class BasketItem {
  private   Product product;
  private   int quantity;

    public BasketItem(Product product, int quantity) {
    }

    public int getQuantity() {
        return this.quantity;
    }

    public double getPrice() {
        return product.getPrice(); // Цена единицы товара
    }
}