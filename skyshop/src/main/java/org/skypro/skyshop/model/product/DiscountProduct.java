package org.skypro.skyshop.model.product;

import java.util.UUID;

public class DiscountProduct extends Product {
    private final double basePrice;
    private final int discount;
    private double price;


    @Override
    public double getPrice() {
        price = basePrice - (basePrice / 100 * discount);
        return price;
    }

    public DiscountProduct(UUID id, String name, int basePrice, int discount, double price) throws IllegalArgumentException {
        super(id, name, price);
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Процент скидки должен быть в диапазоне от 0 до 100 включительно.");
        }
        this.basePrice = basePrice;
        this.discount = discount;

    }

    @Override
    public String toString() {
        return getName() + " стоит " + getPrice() + " базовая цена " + basePrice + " скидка " + (basePrice / 100 * discount);
    }

    public boolean isSpecial() {
        return true;
    }

    @Override
    public String getSearchTerm() {
        return this.getName();
    }
}