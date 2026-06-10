package com.library.library.exception;

public class StaffNotFoundException extends RuntimeException{

    public StaffNotFoundException(Long id) {

        super("StaffNotFoundExceptionn" + id);

    }

    public StaffNotFoundException(String message) {
        super(message);
    }
}
