package com.product_service.exceptionhandler;

public class DuplicateProductSkuException extends RuntimeException{
    public DuplicateProductSkuException(String message) {
        super(message);
    }
}
