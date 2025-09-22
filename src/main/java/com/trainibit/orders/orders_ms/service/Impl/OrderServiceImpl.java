package com.trainibit.orders.orders_ms.service.Impl;

import com.trainibit.orders.orders_ms.dto.external.ProductResponse;
import com.trainibit.orders.orders_ms.dto.external.ProductUpdateRequest;
import com.trainibit.orders.orders_ms.dto.external.StoreResponse;
import com.trainibit.orders.orders_ms.dto.request.OrderRequest;
import com.trainibit.orders.orders_ms.dto.response.OrderResponse;
import com.trainibit.orders.orders_ms.error.WithoutStockExceptionHandler;
import com.trainibit.orders.orders_ms.mapper.OrderDetailMapper;
import com.trainibit.orders.orders_ms.model.OrderDetail;
import com.trainibit.orders.orders_ms.model.OrderItem;
import com.trainibit.orders.orders_ms.repository.OrderDetailsRepository;
import com.trainibit.orders.orders_ms.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderDetailsRepository orderDetailsRepository;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderDetailMapper.entityToResponseAll(orderDetailsRepository.findAll());
    }

    @Override
    public OrderResponse createOrder(OrderRequest orderRequest) throws WithoutStockExceptionHandler {
        StoreResponse store = inventoryService.getStoreById(orderRequest.getIdShop().intValue());
        OrderDetail makeNewOrder = new OrderDetail();
        List<OrderItem> orderItems = new ArrayList<>();

        orderRequest.getProducts().forEach(item -> {
            ProductResponse product = inventoryService.getProductById(item.getIdProduct());
            int quantity = product.getStock() - item.getQuantity();
            if (quantity < 0) {
                throw new WithoutStockExceptionHandler("Without stock");
            }
            if (product.getStoreId() != store.getId()) {
                throw new WithoutStockExceptionHandler("The product doesn't belong to store");
            }
            OrderItem newOrderItem = new OrderItem();
            newOrderItem.setQuantity(item.getQuantity());
            newOrderItem.setIdProduct(item.getIdProduct());
            newOrderItem.setTotalPrice(item.getTotalPrice());
            newOrderItem.setOrderDetail(makeNewOrder);
            orderItems.add(newOrderItem);

            ProductUpdateRequest updateProduct = new ProductUpdateRequest();
            updateProduct.setStock(quantity);
            inventoryService.updateProduct(product.getId(), updateProduct);
        });

        makeNewOrder.setIdShop(orderRequest.getIdShop());
        makeNewOrder.setName(orderRequest.getNameCustomer());
        makeNewOrder.setEmail(orderRequest.getEmailCustomer());
        makeNewOrder.setMobile(orderRequest.getMobileCustomer());
        makeNewOrder.setDate(orderRequest.getDateDelivery());
        makeNewOrder.setOrderItems(orderItems);

        return orderDetailMapper.entityToResponse(orderDetailsRepository.save(makeNewOrder));

    }
}
