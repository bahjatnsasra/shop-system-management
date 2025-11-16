package com.example.buildingmshop.exception;

public class ConflictException extends RuntimeException {

    private String entityType;
    private String conflictField;
    private Object conflictValue;


    public ConflictException(String entityType, String conflictField, Object conflictValue) {
        super(String.format("%s with %s '%s' already exists", entityType, conflictField, conflictValue));
        this.entityType = entityType;
        this.conflictField = conflictField;
        this.conflictValue = conflictValue;
    }

    public ConflictException(String message) {
        super(message);
    }

    public String getEntityType() { return entityType; }
    public String getConflictField() { return conflictField; }
    public Object getConflictValue() { return conflictValue; }
}
