package com.zynolo_nexus.fleet_service.exception;

import lombok.Getter;

@Getter
public class FleetException extends RuntimeException {

    private final FleetErrorCode errorCode;
    private final Object errors;

    public FleetException(FleetErrorCode errorCode) {
        super(errorCode.getDefaultMessage());
        this.errorCode = errorCode;
        this.errors = null;
    }

    public FleetException(FleetErrorCode errorCode, String message) {
        super(message != null ? message : errorCode.getDefaultMessage());
        this.errorCode = errorCode;
        this.errors = null;
    }

    public FleetException(FleetErrorCode errorCode, String message, Object errors) {
        super(message != null ? message : errorCode.getDefaultMessage());
        this.errorCode = errorCode;
        this.errors = errors;
    }
}