package com.library.library.exception;

public class StudentNotFoundException extends RuntimeException{

    public StudentNotFoundException(Long id) {

        super("student not found with id" + id);

    }

    public StudentNotFoundException(String message) {
        super(message);
    }

}
