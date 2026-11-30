package com.tubuntu.ndolabale.exceptions;

public class EmptyTicketUpdateRequestException extends RuntimeException {
    private static final String MESSAGE = "The update request of ticket with ticketId : %s, is empty. At least one field must be provided";

    public EmptyTicketUpdateRequestException(Object... args) {
        super(String.format(MESSAGE, args));
    }
}
