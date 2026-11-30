package com.tubuntu.ndolabale.entities;

import com.tubuntu.ndolabale.entities.enumeration.PaymentStatus;
import com.tubuntu.ndolabale.serializable.StringListConverter;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@EntityScan
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Receipt {

    @Id
    @Column(length = 36, updatable = false, nullable = false)
    private String id;

    @Convert(converter = StringListConverter.class)
    @Column(columnDefinition = "jsonb")
    private List<String> ticketIds;

    @Column(updatable = false, unique = true)
    private String paymentId;

    @Column(length = 5, updatable = false, unique = true)
    private String ticketCode;

    @Column(length = 36, updatable = false, unique = true)
    private String orderTransactionId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    private LocalDateTime createdAt;

    @PrePersist
    private void ensureId() {
        if (this.id == null || this.id.isBlank()) {
            this.id = UUID.randomUUID().toString();
        }

        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}
