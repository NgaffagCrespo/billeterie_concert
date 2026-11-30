package com.tubuntu.ndolabale.exceptions;

public class RequiredFieldException extends RuntimeException {
    private static final String MESSAGE = "The field : %s, is required. It must not be null or blank";

    public RequiredFieldException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
