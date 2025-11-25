package com.shoppingcart.redcart.exceptions.validation.file;

public class FileSizeExceededException extends RuntimeException{
    public FileSizeExceededException(String message){
        super(message);
    }
}
