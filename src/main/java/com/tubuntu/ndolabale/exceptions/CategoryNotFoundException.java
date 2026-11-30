package com.tubuntu.ndolabale.exceptions;

public class CategoryNotFoundException extends RuntimeException {
    private static final String MESSAGE = "No ticket with category : %s, was found in the system. Create it first or change Category";

    public CategoryNotFoundException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
