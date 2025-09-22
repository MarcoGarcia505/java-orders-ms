package com.trainibit.orders.orders_ms.dto.external;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StoreResponse {
    private Long id;
    private String name;
    private String firstAddress;
    private String secondAddress;
    private String thirdAddress;
}
