package com.tubuntu.ndolabale.exceptions;

public class InvalidUnitPriceException extends RuntimeException {
    private static final String MESSAGE = "The unit price : %s, is invalid. It must be greater than 0";

    public InvalidUnitPriceException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
