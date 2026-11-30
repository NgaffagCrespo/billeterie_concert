package com.tubuntu.ndolabale.exceptions;

public class CategoryAlreadyExistException extends RuntimeException {
    private static final String MESSAGE = "A ticket with category : %s, already exist in the system. Just update it or change Category";

    public CategoryAlreadyExistException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
