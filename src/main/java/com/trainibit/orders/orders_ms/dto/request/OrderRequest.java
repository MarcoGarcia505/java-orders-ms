package com.trainibit.orders.orders_ms.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class OrderRequest {
    private Long idShop;
    private String nameCustomer;
    private String emailCustomer;
    private String mobileCustomer;
    private LocalDate dateDelivery;
    private List<ItemRequest> products;
}
