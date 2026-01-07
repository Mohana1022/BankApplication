package com.demo.bankapplication.exception;

public class CardAlreadyIssuedException extends RuntimeException {

    public CardAlreadyIssuedException(String message) {
        super(message);
    }
}
