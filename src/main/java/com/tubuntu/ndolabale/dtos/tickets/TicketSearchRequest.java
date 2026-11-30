package com.tubuntu.ndolabale.dtos.tickets;

import com.tubuntu.ndolabale.entities.enumeration.TicketCategory;

public record TicketSearchRequest(
        String ticketId,
        TicketCategory category,
        Double unitPrice
) {
}
