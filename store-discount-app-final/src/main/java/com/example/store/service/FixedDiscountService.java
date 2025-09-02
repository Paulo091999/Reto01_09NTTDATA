
package com.example.store.service;

import org.springframework.stereotype.Component;

@Component("fixedDiscountService")
public class FixedDiscountService implements DiscountService {
    @Override
    public double applyDiscount(double price) {
        return price - 10;
    }
}
