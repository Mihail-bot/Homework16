package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {
    private double price;

//
    @Override
    public double getPrice() {
        return price;

    }

    public SimpleProduct(UUID id, String name, double price) throws IllegalArgumentException {
        super(id, name, price);
        if (price <= 0) {
            throw new IllegalArgumentException("Цена должна быть строго больше нуля.");
        }
        this.price = price;

    }

    @Override
    public String toString() {
        return getName() + " стоит " + price;
    }

    public boolean isSpecial() {
        return false;
    }

    @Override
    public String getSearchTerm() {
        return this.getName();
    }

}
