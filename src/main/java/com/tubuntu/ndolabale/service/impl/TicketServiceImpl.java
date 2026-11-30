package com.tubuntu.ndolabale.service.impl;

import com.tubuntu.ndolabale.dtos.tickets.TicketRequest;
import com.tubuntu.ndolabale.dtos.tickets.TicketResponse;
import com.tubuntu.ndolabale.dtos.tickets.TicketSearchRequest;
import com.tubuntu.ndolabale.dtos.tickets.TicketUpdateRequest;
import com.tubuntu.ndolabale.entities.Tickets;
import com.tubuntu.ndolabale.entities.enumeration.TicketCategory;
import com.tubuntu.ndolabale.exceptions.CategoryAlreadyExistException;
import com.tubuntu.ndolabale.exceptions.CategoryNotFoundException;
import com.tubuntu.ndolabale.exceptions.EmptyTicketUpdateRequestException;
import com.tubuntu.ndolabale.exceptions.InvalidDescriptionException;
import com.tubuntu.ndolabale.exceptions.InvalidStockException;
import com.tubuntu.ndolabale.exceptions.InvalidUnitPriceException;
import com.tubuntu.ndolabale.exceptions.RequiredFieldException;
import com.tubuntu.ndolabale.exceptions.TicketNotFoundException;
import com.tubuntu.ndolabale.exceptions.TicketNotUpdatedException;
import com.tubuntu.ndolabale.exceptions.UnitPriceNotFoundException;
import com.tubuntu.ndolabale.mappers.TicketMapper;
import com.tubuntu.ndolabale.repository.TicketRepository;
import com.tubuntu.ndolabale.service.TicketService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TicketServiceImpl implements TicketService {
    private static final int DESCRIPTION_MAX_LENGTH = 255;
    private static final String[] UPDATABLE_FIELDS = {
            "description",
            "category",
            "unitPrice",
            "stock",
            "ticketStatus",
            "ticketRequest",
            "ticketSearchRequest",
            "ticketId"
    };

    private final TicketMapper ticketMapper;
    private final TicketRepository ticketRepository;

    /**
     * Builds the ticket service with its mapper and repository.
     */
    public TicketServiceImpl(TicketMapper ticketMapper,  TicketRepository ticketRepository) {
        this.ticketMapper = ticketMapper;
        this.ticketRepository = ticketRepository;
    }

    /**
     * Creates a new ticket after validating the request values and checking
     * that no ticket with the same category already exists.
     *
     * @param ticketRequest the values of the ticket to create
     * @return the saved ticket
     */
    @Override
    public TicketResponse saveTicket(TicketRequest  ticketRequest) {
        checkTicketRequest(ticketRequest);
        checkCategory(ticketRequest);
        Tickets ticket = ticketMapper.ticketRequestToTicket(ticketRequest);
        Tickets saved = ticketRepository.save(ticket);

        return ticketMapper.ticketToTicketResponse(saved);
    }

    /**
     * Creates a lot of new tickets after validating the request values and checking
     * @param ticketRequests list of tickets to create
     *
     * @return the tickets saved
     */
    @Override
    public List<TicketResponse> saveManyTickets(List<TicketRequest> ticketRequests) {
        return ticketRequests.stream().map(
                this::saveTicket
        ).toList();
    }

    /**
     * Retrieves the ticket matching the ticketId given in the search request.
     *
     * @param ticketSearchRequest the search criteria, ticketId is required
     * @return the ticket found
     */
    @Override
    @Transactional(readOnly = true)
    public TicketResponse getTicketByTicketId(TicketSearchRequest ticketSearchRequest) {
        checkTicketSearchRequest(ticketSearchRequest);
        checkTicketId(ticketSearchRequest.ticketId());
        Tickets ticket = findTicketByTicketId(ticketSearchRequest.ticketId());

        return ticketMapper.ticketToTicketResponse(ticket);
    }

    /**
     * Retrieves the ticket matching the category given in the search request.
     *
     * @param ticketSearchRequest the search criteria, category is required
     * @return the ticket found
     */
    @Override
    @Transactional(readOnly = true)
    public TicketResponse getTicketByCategory(TicketSearchRequest ticketSearchRequest) {
        checkTicketSearchRequest(ticketSearchRequest);
        if (ticketSearchRequest.category() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[1]);
        }
        Tickets ticket = findTicketByCategory(ticketSearchRequest.category());

        return ticketMapper.ticketToTicketResponse(ticket);
    }

    /**
     * Retrieves all the tickets matching the unit price given in the search request.
     *
     * @param ticketSearchRequest the search criteria, unitPrice is required
     * @return the list of tickets found
     */
    @Override
    @Transactional(readOnly = true)
    public List<TicketResponse> getTicketsByUnitPrice(TicketSearchRequest ticketSearchRequest) {
        checkTicketSearchRequest(ticketSearchRequest);
        if (ticketSearchRequest.unitPrice() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[2]);
        }
        checkUnitPrice(ticketSearchRequest.unitPrice());
        List<Tickets> tickets = findTicketsByUnitPrice(ticketSearchRequest.unitPrice());

        return ticketMapper.ticketsToTicketsResponse(tickets);
    }

    /**
     * Updates in one operation every non-null field of the update request
     * on the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new values, at least one field is required
     * @return the updated ticket
     */
    @Override
    public TicketResponse updateTicket(TicketUpdateRequest ticketUpdateRequest) {
        if (ticketUpdateRequest == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[5]);
        }
        checkTicketId(ticketUpdateRequest.ticketId());
        checkTicketUpdateRequestNotEmpty(ticketUpdateRequest);
        Tickets ticket = findTicketByTicketId(ticketUpdateRequest.ticketId());
        checkTicketUpdateRequest(ticketUpdateRequest, ticket);
        ticketMapper.updateTicketFromTicketUpdateRequest(ticketUpdateRequest, ticket);
        Tickets ticketUpdated = ticketRepository.save(ticket);

        return ticketMapper.ticketToTicketResponse(ticketUpdated);
    }

    /**
     * Updates only the description of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new description
     * @return the updated ticket
     */
    @Override
    public TicketResponse updateTicketDescription(TicketUpdateRequest ticketUpdateRequest) {
        checkTicketUpdateRequestAndTicketId(ticketUpdateRequest);
        if (ticketUpdateRequest.description() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[0]);
        }
        checkDescription(ticketUpdateRequest.description());
        int updated = ticketRepository.updateDescriptionByTicketId(
                ticketUpdateRequest.ticketId(), ticketUpdateRequest.description());

        checkTicketUpdated(updated, ticketUpdateRequest.ticketId(), UPDATABLE_FIELDS[0]);

        Tickets ticketObtained = findTicketByTicketId(ticketUpdateRequest.ticketId());

        return ticketMapper.ticketToTicketResponse(ticketObtained);
    }

    /**
     * Updates only the category of the ticket identified by its ticketId,
     * provided the new category is not already used by another ticket.
     *
     * @param ticketUpdateRequest the ticketId and the new category
     * @return the updated ticket
     */
    @Override
    public TicketResponse updateTicketCategory(TicketUpdateRequest ticketUpdateRequest) {
        checkTicketUpdateRequestAndTicketId(ticketUpdateRequest);
        if (ticketUpdateRequest.category() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[1]);
        }
        Tickets ticket = findTicketByTicketId(ticketUpdateRequest.ticketId());

        checkCategoryForUpdate(ticketUpdateRequest.category(), ticket);

        int updated = ticketRepository.updateCategoryByTicketId(
                ticketUpdateRequest.ticketId(), ticketUpdateRequest.category());
        checkTicketUpdated(updated, ticketUpdateRequest.ticketId(), UPDATABLE_FIELDS[1]);

        Tickets ticketObtained = findTicketByTicketId(ticketUpdateRequest.ticketId());

        return ticketMapper.ticketToTicketResponse(ticketObtained);
    }

    /**
     * Updates only the unit price of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new unit price
     * @return the updated ticket
     */
    @Override
    public TicketResponse updateTicketUnitPrice(TicketUpdateRequest ticketUpdateRequest) {
        checkTicketUpdateRequestAndTicketId(ticketUpdateRequest);
        if (ticketUpdateRequest.unitPrice() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[2]);
        }
        checkUnitPrice(ticketUpdateRequest.unitPrice());
        int updated = ticketRepository.updateUnitPriceByTicketId(
                ticketUpdateRequest.ticketId(), ticketUpdateRequest.unitPrice());
        checkTicketUpdated(updated, ticketUpdateRequest.ticketId(), UPDATABLE_FIELDS[2]);

        Tickets ticketObtained = findTicketByTicketId(ticketUpdateRequest.ticketId());

        return ticketMapper.ticketToTicketResponse(ticketObtained);
    }

    /**
     * Updates only the stock of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new stock
     * @return the updated ticket
     */
    @Override
    public TicketResponse updateTicketStock(TicketUpdateRequest ticketUpdateRequest) {
        checkTicketUpdateRequestAndTicketId(ticketUpdateRequest);
        if (ticketUpdateRequest.stock() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[3]);
        }
        checkStock(ticketUpdateRequest.stock());
        int updated = ticketRepository.updateStockByTicketId(
                ticketUpdateRequest.ticketId(), ticketUpdateRequest.stock());
        checkTicketUpdated(updated, ticketUpdateRequest.ticketId(), UPDATABLE_FIELDS[3]);

        Tickets ticketObtained = findTicketByTicketId(ticketUpdateRequest.ticketId());

        return ticketMapper.ticketToTicketResponse(ticketObtained);
    }

    /**
     * Updates only the status of the ticket identified by its ticketId.
     *
     * @param ticketUpdateRequest the ticketId and the new status
     * @return the updated ticket
     */
    @Override
    public TicketResponse updateTicketStatus(TicketUpdateRequest ticketUpdateRequest) {
        checkTicketUpdateRequestAndTicketId(ticketUpdateRequest);
        if (ticketUpdateRequest.ticketStatus() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[4]);
        }
        int updated = ticketRepository.updateTicketStatusByTicketId(
                ticketUpdateRequest.ticketId(), ticketUpdateRequest.ticketStatus());
        checkTicketUpdated(updated, ticketUpdateRequest.ticketId(), UPDATABLE_FIELDS[4]);

        Tickets ticketObtained = findTicketByTicketId(ticketUpdateRequest.ticketId());

        return ticketMapper.ticketToTicketResponse(ticketObtained);
    }

    /**
     * Checks that the update request is not null and that its ticketId is provided.
     */
    private void checkTicketUpdateRequestAndTicketId(TicketUpdateRequest ticketUpdateRequest) {
        if (ticketUpdateRequest == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[5]);
        }
        checkTicketId(ticketUpdateRequest.ticketId());
    }

    /**
     * Checks that exactly one row was updated in the table, otherwise throws an exception.
     */
    private void checkTicketUpdated(int updated, String ticketId, String field) {
        if (updated == 0) {
            throw new TicketNotFoundException(ticketId);
        }
        if (updated != 1) {
            throw new TicketNotUpdatedException(field, ticketId, updated);
        }
    }

    /**
     * Checks that the creation request is not null and that all its values are valid.
     */
    private void checkTicketRequest(TicketRequest ticketRequest) {
        if (ticketRequest == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[5]);
        }
        if (ticketRequest.getCategory() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[1]);
        }
        if (ticketRequest.getDescription() == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[0]);
        }
        checkDescription(ticketRequest.getDescription());
        checkUnitPrice(ticketRequest.getUnitPrice());
        checkStock(ticketRequest.getStock());
    }

    /**
     * Checks that the update request contains at least one field to update.
     */
    private void checkTicketUpdateRequestNotEmpty(TicketUpdateRequest ticketUpdateRequest) {
        if (ticketUpdateRequest.description() == null
                && ticketUpdateRequest.category() == null
                && ticketUpdateRequest.unitPrice() == null
                && ticketUpdateRequest.stock() == null
                && ticketUpdateRequest.ticketStatus() == null) {
            throw new EmptyTicketUpdateRequestException(ticketUpdateRequest.ticketId());
        }
    }

    /**
     * Checks the values of every field provided in the update request.
     */
    private void checkTicketUpdateRequest(TicketUpdateRequest ticketUpdateRequest, Tickets ticket) {
        checkDescription(ticketUpdateRequest.description());
        checkCategoryForUpdate(ticketUpdateRequest.category(), ticket);
        checkUnitPrice(ticketUpdateRequest.unitPrice());
        checkStock(ticketUpdateRequest.stock());
    }

    /**
     * Checks that the search request is not null.
     */
    private void checkTicketSearchRequest(TicketSearchRequest ticketSearchRequest) {
        if (ticketSearchRequest == null) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[6]);
        }
    }

    /**
     * Checks that the ticketId is neither null nor blank.
     */
    private void checkTicketId(String ticketId) {
        if (ticketId == null || ticketId.isBlank()) {
            throw new RequiredFieldException(UPDATABLE_FIELDS[7]);
        }
    }

    /**
     * Checks that the description, when provided, is not blank and does not exceed the maximum length.
     */
    private void checkDescription(String description) {
        if (description != null
                && (description.isBlank() || description.length() > DESCRIPTION_MAX_LENGTH)) {
            throw new InvalidDescriptionException(DESCRIPTION_MAX_LENGTH);
        }
    }

    /**
     * Checks that the new category is not already used by another ticket.
     */
    private void checkCategoryForUpdate(TicketCategory category, Tickets ticket) {
        if (category == null || category == ticket.getCategory()) {
            return;
        }
        Tickets existing = ticketRepository.findByCategory(category);
        if (existing != null) {
            throw new CategoryAlreadyExistException(category);
        }
    }

    /**
     * Checks that the unit price, when provided, is a finite number greater than 0.
     */
    private void checkUnitPrice(Double unitPrice) {
        if (unitPrice != null && (unitPrice.isNaN() || unitPrice.isInfinite() || unitPrice <= 0)) {
            throw new InvalidUnitPriceException(unitPrice);
        }
    }

    /**
     * Checks that the stock, when provided, is greater than or equal to 0.
     */
    private void checkStock(Integer stock) {
        if (stock != null && stock < 0) {
            throw new InvalidStockException(stock);
        }
    }

    /**
     * Checks that no ticket with the category of the creation request already exists.
     */
    private void checkCategory(TicketRequest  ticketRequest) {
        Tickets ticket = ticketRepository.findByCategory(ticketRequest.getCategory());
        if (ticket != null) {
            throw new CategoryAlreadyExistException(ticketRequest.getCategory());
        }
    }

    /**
     * Finds the ticket matching the ticketId, otherwise throws an exception.
     */
    private Tickets findTicketByTicketId(String ticketId) {
        Tickets ticket = ticketRepository.findByTicketId(ticketId);
        if (ticket == null) {
            throw new TicketNotFoundException(ticketId);
        }
        return ticket;
    }

    /**
     * Finds the ticket matching the category, otherwise throws an exception.
     */
    private Tickets findTicketByCategory(TicketCategory category) {
        Tickets ticket = ticketRepository.findByCategory(category);
        if (ticket == null) {
            throw new CategoryNotFoundException(category);
        }
        return ticket;
    }

    /**
     * Finds all the tickets matching the unit price, otherwise throws an exception.
     */
    private List<Tickets> findTicketsByUnitPrice(double unitPrice) {
        List<Tickets> tickets = ticketRepository.findByUnitPrice(unitPrice);
        if (tickets.isEmpty()) {
            throw new UnitPriceNotFoundException(unitPrice);
        }
        return tickets;
    }
}
