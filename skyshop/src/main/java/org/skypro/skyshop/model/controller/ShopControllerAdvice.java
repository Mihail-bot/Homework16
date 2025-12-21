package org.skypro.skyshop.model.controller;

import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.exception.ShopError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ShopControllerAdvice {


    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException ex) {

        ShopError shopError = new ShopError(
                "PRODUCT_NOT_FOUND",
                "Запрашиваемый товар не найден."
        );


        return new ResponseEntity<>(shopError, HttpStatus.NOT_FOUND);
    }
}