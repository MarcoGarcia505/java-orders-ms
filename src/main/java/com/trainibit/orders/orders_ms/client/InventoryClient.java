package com.trainibit.orders.orders_ms.client;

import com.trainibit.orders.orders_ms.dto.external.ProductResponse;
import com.trainibit.orders.orders_ms.dto.external.ProductUpdateRequest;
import com.trainibit.orders.orders_ms.dto.external.StoreResponse;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "inventory-ms", url = "http://localhost:8080/api/v1")
public interface InventoryClient {
    @GetMapping("/products/{idProduct}")
    ProductResponse getProductById(@PathVariable Long idProduct);

    @PutMapping("/products/{idProduct}")
    ProductResponse updateProduct(@PathVariable Long idProduct, @Valid @RequestBody ProductUpdateRequest productUpdateRequest);

    // Section stores
    @GetMapping("/stores/{idStore}")
    StoreResponse getStoreById(@PathVariable int idStore);
}
