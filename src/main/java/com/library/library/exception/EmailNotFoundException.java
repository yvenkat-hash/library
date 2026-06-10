package com.library.library.exception;

public class EmailNotFoundException extends RuntimeException{

    public EmailNotFoundException(Long email) {

        super("Email not found Exception" + email);

    }

    public EmailNotFoundException(String message) {
        super(message);
    }
}
