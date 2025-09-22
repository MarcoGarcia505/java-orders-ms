package com.trainibit.orders.orders_ms.dto.external;

import lombok.Data;

@Data
public class ProductResponse {
    private Long id;
    private String sku;
    private String name;
    private Integer stock;
    private Double price;
    private Long categoryId;
    private Long storeId;
}
