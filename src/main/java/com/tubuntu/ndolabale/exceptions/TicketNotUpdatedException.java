package com.tubuntu.ndolabale.exceptions;

public class TicketNotUpdatedException extends RuntimeException {
    private static final String MESSAGE = "The update of field : %s, for ticket with ticketId : %s, failed. %s row(s) updated instead of 1";

    public TicketNotUpdatedException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
