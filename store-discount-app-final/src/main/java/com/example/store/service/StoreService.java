
package com.example.store.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class StoreService {

    private final ApplicationContext context;

    @Autowired
    public StoreService(ApplicationContext context) {
        this.context = context;
    }

    public double calculatePrice(double price, String type) {
        DiscountService discountService;
        switch (type.toLowerCase()) {
            case "percentage":
                discountService = context.getBean("percentageDiscountService", DiscountService.class);
                break;
            case "fixed":
            default:
                discountService = context.getBean("fixedDiscountService", DiscountService.class);
        }
        return discountService.applyDiscount(price);
    }
}
