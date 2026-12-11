package com.ksynerx.vietfulemulator;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record Product(
    String productId,
    String sku,
    String name,
    BigDecimal price,
    int quantity,
    OffsetDateTime updatedAt
) {}
