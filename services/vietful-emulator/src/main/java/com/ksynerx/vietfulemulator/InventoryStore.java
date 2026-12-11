package com.ksynerx.vietfulemulator;

import net.datafaker.Faker;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InventoryStore {
    private final Faker faker = new Faker();
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    public InventoryStore() {
        for (int i = 1; i <= 10; i++) {
            addRandomProduct();
        }
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public Product addRandomProduct() {
        String id = "PRD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String sku = "SKU-" + faker.number().digits(6);
        String name = faker.commerce().productName();
        BigDecimal price = BigDecimal.valueOf(faker.number().randomDouble(2, 10, 500));
        int quantity = faker.number().numberBetween(1, 200);

        Product product = new Product(id, sku, name, price, quantity, OffsetDateTime.now());
        products.put(id, product);
        return product;
    }

    public Product mutateRandomProduct() {
        if (products.isEmpty()) {
            return addRandomProduct();
        }
        List<String> keys = new ArrayList<>(products.keySet());
        String randomId = keys.get(faker.number().numberBetween(0, keys.size()));
        Product old = products.get(randomId);

        BigDecimal newPrice = BigDecimal.valueOf(faker.number().randomDouble(2, 10, 500));
        int newQty = faker.number().numberBetween(0, 300);

        Product updated = new Product(
                old.productId(), old.sku(), old.name(), newPrice, newQty, OffsetDateTime.now()
        );
        products.put(randomId, updated);
        return updated;
    }
}