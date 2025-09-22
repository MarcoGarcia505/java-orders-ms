package com.trainibit.orders.orders_ms.error;

public class WithoutStockExceptionHandler extends RuntimeException{
    public WithoutStockExceptionHandler() {
        super();
    }

    public WithoutStockExceptionHandler(String message) {
        super(message);
    }

    public WithoutStockExceptionHandler(String message, Throwable cause) {
        super(message, cause);
    }

    public WithoutStockExceptionHandler(Throwable cause) {
        super(cause);
    }
}
