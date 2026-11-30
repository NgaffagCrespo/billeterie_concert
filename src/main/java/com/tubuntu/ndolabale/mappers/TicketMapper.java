package com.tubuntu.ndolabale.mappers;

import com.tubuntu.ndolabale.dtos.tickets.TicketRequest;
import com.tubuntu.ndolabale.dtos.tickets.TicketResponse;
import com.tubuntu.ndolabale.dtos.tickets.TicketUpdateRequest;
import com.tubuntu.ndolabale.entities.Tickets;

import java.util.List;

public interface TicketMapper {
    Tickets ticketRequestToTicket(TicketRequest ticketRequest);
    TicketResponse ticketToTicketResponse(Tickets ticket);
    List<Tickets> ticketRequestsToTicketsList(List<TicketRequest> ticketRequests);
    List<TicketResponse> ticketsToTicketsResponse(List<Tickets> tickets);
    void updateTicketFromTicketUpdateRequest(TicketUpdateRequest ticketUpdateRequest, Tickets ticket);
}
