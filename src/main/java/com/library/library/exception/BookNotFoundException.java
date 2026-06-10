package com.library.library.exception;

public class BookNotFoundException extends RuntimeException{
    public BookNotFoundException(Long email) {

        super("Email not found Exception" + email);

    }

    public BookNotFoundException(String message) {
        super(message);
    }
}
