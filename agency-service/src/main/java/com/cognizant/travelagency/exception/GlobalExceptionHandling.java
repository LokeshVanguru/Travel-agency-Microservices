package com.cognizant.travelagency.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {

    @ExceptionHandler(AgencyNotFoundException.class)
    public ResponseEntity<String> handleAgencyNotFound(AgencyNotFoundException ex) {

        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
    

@ExceptionHandler(DuplicateAgencyException.class)
public ResponseEntity<String> handleDuplicateAgency(DuplicateAgencyException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
}

}
