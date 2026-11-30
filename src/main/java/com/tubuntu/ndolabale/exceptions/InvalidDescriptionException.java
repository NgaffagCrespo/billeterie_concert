package com.tubuntu.ndolabale.exceptions;

public class InvalidDescriptionException extends RuntimeException {
    private static final String MESSAGE = "The description is invalid. It must not be blank and must not exceed %s characters";

    public InvalidDescriptionException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
