package com.shoppingcart.redcart.exceptions.system;

public class DatabaseException extends RuntimeException{
    public DatabaseException(String message, Throwable cause){
        super(message, cause);
    }
}
