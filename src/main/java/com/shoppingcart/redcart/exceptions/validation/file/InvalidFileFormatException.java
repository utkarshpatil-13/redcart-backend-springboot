package com.shoppingcart.redcart.exceptions.validation.file;

public class InvalidFileFormatException extends RuntimeException{
    public InvalidFileFormatException(String message){
        super(message);
    }
}
