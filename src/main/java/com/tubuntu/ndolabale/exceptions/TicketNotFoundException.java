package com.tubuntu.ndolabale.exceptions;

public class TicketNotFoundException extends RuntimeException {
    private static final String MESSAGE = "No ticket with ticketId : %s, was found in the system.";

    public TicketNotFoundException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
