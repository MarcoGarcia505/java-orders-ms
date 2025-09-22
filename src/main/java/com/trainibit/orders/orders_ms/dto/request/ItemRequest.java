package com.trainibit.orders.orders_ms.dto.request;

import lombok.Data;

@Data
public class ItemRequest {
    private Long idProduct;
    private Integer quantity;
    private Double totalPrice;
}
