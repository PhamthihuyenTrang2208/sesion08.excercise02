package com.example.session08excercise02.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<?>handlerArithmetic(ArithmeticException ex)
    {
        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "status",400,
                        "message","Không thể chia cho 0",
                        "timestamp", LocalDateTime.now()
                ));
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?>handlerTypeMismatch(MethodArgumentTypeMismatchException ex){
        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "status",400,
                        "message","Dữ liệu nhập vào phải là số",
                        "timestamp", LocalDateTime.now()
                ));

    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?>handlerOther( Exception ex){
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "status",500,
                        "message","Dữ liệu nhập vào phải là số",
                        "timestamp", LocalDateTime.now()
                ));
    }
}
