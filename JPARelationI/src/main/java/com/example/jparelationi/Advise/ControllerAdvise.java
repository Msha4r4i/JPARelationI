package com.example.jparelationi.Advise;

import com.example.jparelationi.Api.Api;
import com.example.jparelationi.Api.ApiException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.InvalidDataAccessResourceUsageException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.sql.SQLIntegrityConstraintViolationException;

@ControllerAdvice
public class ControllerAdvise {
    @ExceptionHandler(value = ApiException.class)
    public ResponseEntity<Api> ApiException(ApiException e){
        String message =e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<Api> MethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String message = e.getFieldError().getDefaultMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = ConstraintViolationException.class)
    public ResponseEntity<Api> ConstraintViolationException(ConstraintViolationException e) {
        String message =e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }



    @ExceptionHandler(value = SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<Api> SQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException e){
        String message=e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = InvalidDataAccessResourceUsageException.class )
    public ResponseEntity<Api> InvalidDataAccessResourceUsageException(InvalidDataAccessResourceUsageException e){
        String message=e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = DataIntegrityViolationException.class)
    public ResponseEntity<Api> DataIntegrityViolationException(DataIntegrityViolationException e){
        String message=e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Api> HttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        String message = e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = HttpMessageNotReadableException.class)
    public ResponseEntity<Api> HttpMessageNotReadableException(HttpMessageNotReadableException e) {
        String message = e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }


    @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Api> MethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        String message = e.getMessage();
        return ResponseEntity.status(400).body(new Api(message));
    }
}
