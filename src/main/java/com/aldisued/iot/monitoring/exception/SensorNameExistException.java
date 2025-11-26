package com.aldisued.iot.monitoring.exception;

public class SensorNameExistException extends RuntimeException {
    public SensorNameExistException(String message) {
        super(message);
    }
}
