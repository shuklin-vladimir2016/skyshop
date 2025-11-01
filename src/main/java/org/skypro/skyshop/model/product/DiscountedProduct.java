package org.skypro.skyshop.model.product;

import java.util.UUID;

public class DiscountedProduct extends Product {
    private final int discountPercent;
    private final int basicPrice;

    public DiscountedProduct(UUID id, String name, int basicPrice, int discountPercent) {
        super (id, name);
        if (basicPrice <= 0) {
            throw new IllegalArgumentException("Базовая цена не может быть отрицательной");
        }
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Процент скидки должен быть от 0 до 100");
        }
        this.basicPrice = basicPrice;
        this.discountPercent = discountPercent;
    }

    @Override
    public int getPrice() {
        return basicPrice - (basicPrice * discountPercent / 100);
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public int getBasicPrice() {
        return basicPrice;
    }
}
