package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.exception.SensorNameExistException;
import com.aldisued.iot.monitoring.exception.SensorNameMissingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(SensorNameMissingException.class)
    public ResponseEntity<?> handleSensorNameMissingException(SensorNameMissingException ex) {
        return ResponseEntity.badRequest().build();
    }

    @ExceptionHandler(SensorNameExistException.class)
    public ResponseEntity<?> handleSensorNameMissingException(SensorNameExistException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}
