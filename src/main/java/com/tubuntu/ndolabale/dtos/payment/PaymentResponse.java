package com.tubuntu.ndolabale.dtos.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
    private String merchantReferenceId;
    private String orderTransactionId;
    private String customerName;
    private String notifNumber;
    private String ticketCode;
    private String redirectUrl;
}
