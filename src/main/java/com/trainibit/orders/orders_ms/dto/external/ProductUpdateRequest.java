package com.trainibit.orders.orders_ms.dto.external;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ProductUpdateRequest {
    private String sku;
    private String name;
    @PositiveOrZero
    private Integer stock;
    @PositiveOrZero
    private Double price;
    @Positive
    private Long categoryId;
    @Positive
    private Long storeId;
}