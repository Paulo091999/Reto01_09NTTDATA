
package com.example.store.controller;

import com.example.store.service.StoreService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping("/price")
    public double getPrice(@RequestParam double price, 
                           @RequestParam(defaultValue = "fixed") String type) {
        return storeService.calculatePrice(price, type);
    }
}
