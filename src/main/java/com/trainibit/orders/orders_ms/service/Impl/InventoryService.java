package com.trainibit.orders.orders_ms.service.Impl;

import com.trainibit.orders.orders_ms.client.InventoryClient;
import com.trainibit.orders.orders_ms.dto.external.ProductResponse;
import com.trainibit.orders.orders_ms.dto.external.ProductUpdateRequest;
import com.trainibit.orders.orders_ms.dto.external.StoreResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    @Autowired
    private InventoryClient inventoryClient;

    public ProductResponse getProductById(Long idProduct) {
        return inventoryClient.getProductById(idProduct);
    }

    public ProductResponse updateProduct(Long idProduct, ProductUpdateRequest productUpdateRequest) {
        return inventoryClient.updateProduct(idProduct, productUpdateRequest);
    }

    public StoreResponse getStoreById(int idStore) {
        return inventoryClient.getStoreById(idStore);
    }
}
