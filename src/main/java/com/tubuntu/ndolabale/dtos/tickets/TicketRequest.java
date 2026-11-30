package com.tubuntu.ndolabale.dtos.tickets;

import com.tubuntu.ndolabale.entities.enumeration.TicketCategory;
import com.tubuntu.ndolabale.entities.enumeration.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequest {
    private double unitPrice;
    private int stock;
    private String description;
    private TicketCategory category;
}
