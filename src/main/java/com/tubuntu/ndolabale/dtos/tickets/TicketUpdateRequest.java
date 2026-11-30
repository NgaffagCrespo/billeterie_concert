package com.tubuntu.ndolabale.dtos.tickets;

import com.tubuntu.ndolabale.entities.enumeration.TicketCategory;
import com.tubuntu.ndolabale.entities.enumeration.TicketStatus;

public record TicketUpdateRequest(
        String ticketId,
        String description,
        TicketCategory category,
        Double unitPrice,
        Integer stock,
        TicketStatus ticketStatus
) {
}
