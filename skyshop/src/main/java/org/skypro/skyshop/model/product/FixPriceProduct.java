package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    public static final double PRICE=150;

    @Override
    public double getPrice() {
        return PRICE;
    }

    public FixPriceProduct(UUID id, String name, double price) {
        super(id,name, price);
    }

    @Override
    public String toString() {
        return getName() + " фиксированная цена " + getPrice() ;
    }

    public boolean isSpecial(){
        return true;
    }
    @Override
    public String getSearchTerm() {
        return this.getName();
    }
}
