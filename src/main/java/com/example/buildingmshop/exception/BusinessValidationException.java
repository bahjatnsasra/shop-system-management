package com.example.buildingmshop.exception;

public class BusinessValidationException extends RuntimeException {
    private String entityType;
    private String operation;

    // Constructor for business logic violations
    public BusinessValidationException(String entityType, String operation, String reason) {
        super(String.format("Cannot %s %s: %s", operation, entityType.toLowerCase(), reason));
        this.entityType = entityType;
        this.operation = operation;
    }

    public BusinessValidationException(String message) {
        super(message);
    }

    public String getEntityType() { return entityType; }
    public String getOperation() { return operation; }
}
