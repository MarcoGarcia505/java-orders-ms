package com.trainibit.orders.orders_ms.service;

import com.trainibit.orders.orders_ms.dto.request.OrderRequest;
import com.trainibit.orders.orders_ms.dto.response.OrderResponse;
import com.trainibit.orders.orders_ms.error.WithoutStockExceptionHandler;
import com.trainibit.orders.orders_ms.model.OrderDetail;

import java.util.List;

public interface OrderService {
    List<OrderResponse> getAllOrders();
    OrderResponse createOrder(OrderRequest orderRequest) throws WithoutStockExceptionHandler;
}
