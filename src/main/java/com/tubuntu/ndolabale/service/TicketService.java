package com.tubuntu.ndolabale.service;

import com.tubuntu.ndolabale.dtos.tickets.TicketRequest;
import com.tubuntu.ndolabale.dtos.tickets.TicketResponse;
import com.tubuntu.ndolabale.dtos.tickets.TicketSearchRequest;
import com.tubuntu.ndolabale.dtos.tickets.TicketUpdateRequest;

import java.util.List;

public interface TicketService {
    /**
     * Creates a new ticket after validating the request values and checking
     * that no ticket with the same category already exists.
     *
     * @param ticketRequest the values of the ticket to create
     * @return the saved ticket
     */
    TicketResponse saveTicket(TicketRequest ticketRequest);

    /**
     * Retrieves the ticket matching the ticketId given in the search request.
     *
     * @param ticketSearchRequest the search criteria, ticketId is required
     * @return the ticket found
     */
    TicketResponse getTicketByTicketId(TicketSearchRequest ticketSearchRequest);

    /**
     * Retrieves the ticket matching the category given in the search request.
     *
     * @param ticketSearchRequest the search criteria, category is required
     * @return the ticket found
     */
    TicketResponse getTicketByCategory(TicketSearchRequest ticketSearchRequest);

    /**
     * Retrieves all the tickets matching the unit price given in the search request.
     *
     * @param ticketSearchRequest the search criteria, unitPrice is required
     * @return the list of tickets found
     */
    List<TicketResponse> getTicketsByUnitPrice(TicketSearchRequest ticketSearchRequest);

    /**
     * Updates in one operation every non null field of the update request
     * on the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new values, at least one field is required
     * @return the updated ticket
     */
    TicketResponse updateTicket(TicketUpdateRequest ticketUpdateRequest);

    /**
     * Updates only the description of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new description
     * @return the updated ticket
     */
    TicketResponse updateTicketDescription(TicketUpdateRequest ticketUpdateRequest);

    /**
     * Updates only the category of the ticket identified by its ticketId,
     * provided the new category is not already used by another ticket.
     *
     * @param ticketUpdateRequest the ticketId and the new category
     * @return the updated ticket
     */
    TicketResponse updateTicketCategory(TicketUpdateRequest ticketUpdateRequest);

    /**
     * Updates only the unit price of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new unit price
     * @return the updated ticket
     */
    TicketResponse updateTicketUnitPrice(TicketUpdateRequest ticketUpdateRequest);

    /**
     * Updates only the stock of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new stock
     * @return the updated ticket
     */
    TicketResponse updateTicketStock(TicketUpdateRequest ticketUpdateRequest);

    /**
     * Updates only the status of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new status
     * @return the updated ticket
     */
    TicketResponse updateTicketStatus(TicketUpdateRequest ticketUpdateRequest);

    /**
     * Creates a lot of new tickets after validating the request values and checking
     * @param ticketRequests list of tickets to create
     *
     * @return the tickets saved
     */
    List<TicketResponse> saveManyTickets(List<TicketRequest> ticketRequests);
}
