package org.suu.catscrud.exception;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}
