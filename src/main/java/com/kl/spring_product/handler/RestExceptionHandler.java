package com.kl.spring_product.handler;

import com.kl.spring_product.error.ErrorMessage;
import com.kl.spring_product.exception.ResouceNotFindException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(ResouceNotFindException.class)
    public ResponseEntity<?> handleResourceNotFoundException(ResouceNotFindException ex){
        ErrorMessage error = new ErrorMessage("Not Found", HttpStatus.NOT_FOUND.value(), ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

}
