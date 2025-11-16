package com.example.buildingmshop.exception;

public class NotFoundException extends RuntimeException{
    private String entityType;
    private Object entityField;


    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String entityType, Object entityField) {
        super(String.format("%s with '%s' not found", entityType, entityField));
        this.entityType = entityType;
        this.entityField = entityField;
    }

    public NotFoundException(String entityType, String entityField, Object entityFieldValue) {
        super(String.format("%s with '%s': %s not found", entityType, entityField, entityFieldValue));
        this.entityType = entityType;
        this.entityField = entityField;
    }

    // Getters
    public String getEntityType() { return entityType; }
    public Object getEntityField() { return entityField; }
}
