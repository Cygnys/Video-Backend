package com.myapp.exception;

public class UsernamePasswordInvalidException extends RuntimeException {

    public UsernamePasswordInvalidException(String mess) {
        super(mess);
    }
}
