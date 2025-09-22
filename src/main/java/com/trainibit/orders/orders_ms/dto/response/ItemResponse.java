package com.trainibit.orders.orders_ms.dto.response;

import lombok.Data;

@Data
public class ItemResponse {
    private Long id;
    private String nameProduct;
    private Long idProduct;
    private Double priceProduct;
    private Integer quantity;
    private Double totalPrice;
}
