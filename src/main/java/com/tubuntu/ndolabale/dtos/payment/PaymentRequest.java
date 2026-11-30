package com.tubuntu.ndolabale.dtos.payment;

import com.tubuntu.ndolabale.entities.enumeration.PaymentCurrency;
import com.tubuntu.ndolabale.entities.enumeration.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {
    private String paymentNumber;
    private String paymentType;
    private String notifNumber;
    private PaymentMethod paymentMethod;
    private String merchantReference;
    private PaymentCurrency currency;
    private LocalDateTime expiryDate;
    private LocalDateTime orderDate;
    private String returnUrl;
    private String notificationUrl;
    private String customerName;
    private String description;
    private String email;
    private double totalAmount;
    private OwnerId id;
    private Items items;
    private String langKey;
}
