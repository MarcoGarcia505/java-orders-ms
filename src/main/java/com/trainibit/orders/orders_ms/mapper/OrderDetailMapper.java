package com.trainibit.orders.orders_ms.mapper;


import com.trainibit.orders.orders_ms.dto.external.ProductResponse;
import com.trainibit.orders.orders_ms.dto.external.StoreResponse;
import com.trainibit.orders.orders_ms.dto.response.ItemResponse;
import com.trainibit.orders.orders_ms.dto.response.OrderResponse;
import com.trainibit.orders.orders_ms.model.OrderDetail;
import com.trainibit.orders.orders_ms.service.Impl.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderDetailMapper {

    @Autowired
    private InventoryService inventoryService;

    public OrderResponse entityToResponse(OrderDetail orderDetail) {
        StoreResponse store = inventoryService.getStoreById(orderDetail.getIdShop().intValue());

        List<ItemResponse> products = new ArrayList<>();
        orderDetail.getOrderItems().forEach(item -> {
            ProductResponse product = inventoryService.getProductById(item.getIdProduct());
            ItemResponse productResponse = new ItemResponse();
            productResponse.setId(item.getId());
            productResponse.setIdProduct(product.getId());
            productResponse.setNameProduct(product.getName());
            productResponse.setPriceProduct(product.getPrice());
            productResponse.setQuantity(item.getQuantity());
            productResponse.setTotalPrice(item.getTotalPrice());
            products.add(productResponse);
        });

        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(orderDetail.getId());
        orderResponse.setIdStore(store.getId());
        orderResponse.setNameStore(store.getName());
        orderResponse.setNameCustomer(orderDetail.getName());
        orderResponse.setEmailCustomer(orderDetail.getEmail());
        orderResponse.setMobileCustomer(orderDetail.getMobile());
        orderResponse.setDateDelivery(orderDetail.getDate());
        orderResponse.setProducts(products);

        return orderResponse;
    }

    public List<OrderResponse> entityToResponseAll(List<OrderDetail> orderDetails) {
        List<OrderResponse> orderList = orderDetails.stream().map(item -> entityToResponse(item)).toList();
        return orderList;
    }
}
