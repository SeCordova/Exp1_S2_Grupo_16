package com.company;

import decorator.Component;
import decorator.Decorator;

public class DiscountManager{
    private static DiscountManager instance;

    private DiscountManager() {
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    public Component aplicarDescuento(Component product, Decorator discount) {
        return discount;
    }

}
