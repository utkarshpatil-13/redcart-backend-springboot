package com.shoppingcart.redcart.exceptions.resource;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(String message) {
        super(message);
    }
}
