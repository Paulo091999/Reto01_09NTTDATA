
package com.example.store.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class StoreServiceTest {

    @Autowired
    private StoreService storeService;

    @Test
    void testFixedDiscount() {
        double result = storeService.calculatePrice(100, "fixed");
        assertEquals(90, result); // 100 - 10
    }

    @Test
    void testPercentageDiscount() {
        double result = storeService.calculatePrice(100, "percentage");
        assertEquals(90, result); // 100 * 0.9
    }
}
