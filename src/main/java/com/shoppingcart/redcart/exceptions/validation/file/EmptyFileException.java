package com.shoppingcart.redcart.exceptions.validation.file;

public class EmptyFileException extends RuntimeException{
    public EmptyFileException(String message){
        super(message);
    }
}
