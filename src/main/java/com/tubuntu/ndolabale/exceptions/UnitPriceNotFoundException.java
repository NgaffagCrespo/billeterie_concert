package com.tubuntu.ndolabale.exceptions;

public class UnitPriceNotFoundException extends RuntimeException {
    private static final String MESSAGE = "No ticket with unit price : %s, was found in the system.";

    public UnitPriceNotFoundException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
