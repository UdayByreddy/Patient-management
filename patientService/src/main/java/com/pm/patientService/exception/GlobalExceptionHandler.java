package com.pm.patientService.exception;

import ch.qos.logback.core.model.processor.ModelHandlerException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ModelHandlerException.class)
    public ResponseEntity<Map<String,String>> handleExceptionValidation(MethodArgumentNotValidException ex){
        Map<String,String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> erros.put(error.getField(),error.getDefaultMessage()));
        return  ResponseEntity.badRequest().body(erros);
    }
    @ExceptionHandler(EmailAlredyExistsException.class)
    public ResponseEntity<Map<String,String>> handleEmailAlredyExistsException(EmailAlredyExistsException ex){
        Map<String,String> error = new HashMap<>();
        error.put("Message","Email Alredy exists");
        return ResponseEntity.badRequest().body(error);
    }
    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String,String>> handlePatientNotFoundException(PatientNotFoundException ex){
        Map<String,String> error = new HashMap<>();
        error.put("Message","Patient not found");
        return ResponseEntity.badRequest().body(error);
    }
}
