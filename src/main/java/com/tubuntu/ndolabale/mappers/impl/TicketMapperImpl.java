package com.tubuntu.ndolabale.mappers.impl;

import com.tubuntu.ndolabale.dtos.tickets.TicketRequest;
import com.tubuntu.ndolabale.dtos.tickets.TicketResponse;
import com.tubuntu.ndolabale.dtos.tickets.TicketUpdateRequest;
import com.tubuntu.ndolabale.entities.Tickets;
import com.tubuntu.ndolabale.mappers.TicketMapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketMapperImpl implements TicketMapper {
    protected ModelMapper modelMapper;

    public TicketMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Tickets ticketRequestToTicket(TicketRequest ticketRequest) {
        return this.modelMapper.map(ticketRequest, Tickets.class);
    }

    @Override
    public TicketResponse ticketToTicketResponse(Tickets ticket) {
        return this.modelMapper.map(ticket, TicketResponse.class);
    }

    @Override
    public List<Tickets> ticketRequestsToTicketsList(List<TicketRequest> ticketRequests) {
        return ticketRequests.stream().map(
                ticketRequest -> this.modelMapper.map(ticketRequest, Tickets.class)
        ).toList();
    }

    @Override
    public List<TicketResponse> ticketsToTicketsResponse(List<Tickets> tickets) {
        return tickets.stream().map(ticket -> this.modelMapper.map(ticket, TicketResponse.class)
        ).toList();
    }

    @Override
    public void updateTicketFromTicketUpdateRequest(TicketUpdateRequest ticketUpdateRequest, Tickets ticket) {
        if (ticketUpdateRequest.description() != null) {
            ticket.setDescription(ticketUpdateRequest.description());
        }
        if (ticketUpdateRequest.category() != null) {
            ticket.setCategory(ticketUpdateRequest.category());
        }
        if (ticketUpdateRequest.unitPrice() != null) {
            ticket.setUnitPrice(ticketUpdateRequest.unitPrice());
        }
        if (ticketUpdateRequest.stock() != null) {
            ticket.setStock(ticketUpdateRequest.stock());
        }
        if (ticketUpdateRequest.ticketStatus() != null) {
            ticket.setTicketStatus(ticketUpdateRequest.ticketStatus());
        }
    }
}
