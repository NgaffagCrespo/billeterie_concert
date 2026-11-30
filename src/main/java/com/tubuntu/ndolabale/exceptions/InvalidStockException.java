package com.tubuntu.ndolabale.exceptions;

public class InvalidStockException extends RuntimeException {
    private static final String MESSAGE = "The stock : %s, is invalid. It must be greater than or equal to 0";

    public InvalidStockException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
