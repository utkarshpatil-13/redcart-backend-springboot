package com.shoppingcart.redcart.error;

import com.shoppingcart.redcart.exceptions.resource.AlreadyExistsException;
import com.shoppingcart.redcart.exceptions.resource.ResourceNotFoundException;
import com.shoppingcart.redcart.exceptions.system.DatabaseException;
import com.shoppingcart.redcart.exceptions.validation.file.EmptyFileException;
import com.shoppingcart.redcart.exceptions.validation.file.FileSizeExceededException;
import com.shoppingcart.redcart.exceptions.validation.file.InvalidFileFormatException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // -----------------------Resource Exceptions--------------------------------
    @ExceptionHandler(value = ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(ResourceNotFoundException e){
        ApiError apiError = new ApiError("Resource not found! " + e.getMessage(), HttpStatus.NOT_FOUND);
        return ResponseEntity.status(apiError.getStatusCode()).body(apiError); // we can also use the constructor ResponseEntity<>(T body, HttpStatusCode status)
    }

    @ExceptionHandler(value = AlreadyExistsException.class)
    public ResponseEntity<ApiError> handleAlreadyExistsException(AlreadyExistsException e){
        ApiError apiError = new ApiError("Resource already exists! "+ e.getMessage(), HttpStatus.CONFLICT);
        return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
    }

    // -----------------------Validation Exceptions--------------------------------
    @ExceptionHandler({InvalidFileFormatException.class, EmptyFileException.class, FileSizeExceededException.class})
    public ResponseEntity<ApiError> handleValidationExceptions(RuntimeException e){
        ApiError apiError = new ApiError(e.getMessage()+" ", HttpStatus.UNPROCESSABLE_ENTITY);
        return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
    }

    // -----------------------System Exceptions--------------------------------
    @ExceptionHandler(DatabaseException.class)
    public ResponseEntity<ApiError> handleDatabaseException(DatabaseException e) {
        ApiError apiError = new ApiError(e.getMessage()+" ", HttpStatus.INTERNAL_SERVER_ERROR);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiError);
    }

    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception e){
        ApiError apiError = new ApiError("An unexpected error occurred "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
    }

}
