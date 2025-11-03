package org.skypro.skyshop.model.basket;

import org.springframework.beans.factory.annotation.Value;

import java.util.List;

// Немодифицируемый класс для полной корзины пользователя
//@Value
public class UserBasket {
  private   List<BasketItem> items;
  private   double total;

    public UserBasket(List<BasketItem> items, double total) {
        this.items = items;
        this.total = total;
    }
}