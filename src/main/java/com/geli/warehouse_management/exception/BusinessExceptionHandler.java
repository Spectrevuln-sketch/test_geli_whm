package com.geli.warehouse_management.exception;

import com.geli.warehouse_management.dto.general.GeneralResponseOAS;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class BusinessExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<GeneralResponseOAS<Void>> handleBusiness(BusinessException e) {

        GeneralResponseOAS<Void> response =
                new GeneralResponseOAS<>(
                        e.getCode(),
                        e.getMessage(),
                        null
                );

        return ResponseEntity.badRequest().body(response);
    }
}
