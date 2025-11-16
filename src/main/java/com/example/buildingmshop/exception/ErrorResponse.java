package com.example.buildingmshop.exception;

public class ErrorResponse {

    private String message;
    private String error;
    private int status;
    private String path;

    public ErrorResponse(String message, String error, int status, String path) {
        this.message = message;
        this.error = error;
        this.status = status;
        this.path = path;
    }

    public static ErrorResponse badRequest(String message, String path) {
        return new ErrorResponse("Bad Request", message, 400, path);
    }

    public static ErrorResponse notFound(String message, String path) {
        return new ErrorResponse("Not Found", message, 404, path);
    }

    public static ErrorResponse conflict(String message, String path) {
        return new ErrorResponse("Conflict", message, 409, path);
    }

    public static ErrorResponse internalServerError(String message, String path) {
        return new ErrorResponse("Internal Server Error", message, 500, path);
    }


    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

}
