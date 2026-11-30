package com.tubuntu.ndolabale.repository;

import com.tubuntu.ndolabale.entities.Tickets;
import com.tubuntu.ndolabale.entities.enumeration.TicketCategory;
import com.tubuntu.ndolabale.entities.enumeration.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TicketRepository extends JpaRepository<Tickets, String> {
    Tickets findByCategory(TicketCategory category);
    Tickets findByTicketId(String ticketId);
    List<Tickets> findByUnitPrice(double unitPrice);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Tickets t SET t.description = :description WHERE t.ticketId = :ticketId")
    int updateDescriptionByTicketId(@Param("ticketId") String ticketId,
                                    @Param("description") String description);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Tickets t SET t.category = :category WHERE t.ticketId = :ticketId")
    int updateCategoryByTicketId(@Param("ticketId") String ticketId,
                                 @Param("category") TicketCategory category);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Tickets t SET t.unitPrice = :unitPrice WHERE t.ticketId = :ticketId")
    int updateUnitPriceByTicketId(@Param("ticketId") String ticketId,
                                  @Param("unitPrice") double unitPrice);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Tickets t SET t.stock = :stock WHERE t.ticketId = :ticketId")
    int updateStockByTicketId(@Param("ticketId") String ticketId,
                              @Param("stock") int stock);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE Tickets t SET t.ticketStatus = :ticketStatus WHERE t.ticketId = :ticketId")
    int updateTicketStatusByTicketId(@Param("ticketId") String ticketId,
                                     @Param("ticketStatus") TicketStatus ticketStatus);
}
