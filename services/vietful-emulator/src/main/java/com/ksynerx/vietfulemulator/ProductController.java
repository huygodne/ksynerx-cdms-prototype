package com.ksynerx.vietfulemulator;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final InventoryStore store;

    public ProductController(InventoryStore store) {
        this.store = store;
    }

    @GetMapping
    public List<Product> listProducts() {
        return store.getAllProducts();
    }

    @PostMapping("/generate")
    public Product generateNew() {
        return store.addRandomProduct();
    }

    @PostMapping("/mutate")
    public Product mutateOne() {
        return store.mutateRandomProduct();
    }
}