
package com.example.store.service;

import org.springframework.stereotype.Component;

@Component("percentageDiscountService")
public class PercentageDiscountService implements DiscountService {
    @Override
    public double applyDiscount(double price) {
        return price * 0.9;
    }
}
