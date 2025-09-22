package com.trainibit.orders.orders_ms.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private Long idStore;
    private String nameStore;

    private String nameCustomer;
    private String emailCustomer;
    private String mobileCustomer;
    private LocalDate dateDelivery;

    private List<ItemResponse> products;
}
