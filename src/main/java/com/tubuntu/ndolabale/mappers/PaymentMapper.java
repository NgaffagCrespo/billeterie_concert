package com.tubuntu.ndolabale.mappers;

import com.tubuntu.ndolabale.dtos.payment.PaymentRequest;
import com.tubuntu.ndolabale.dtos.payment.PaymentResponse;
import com.tubuntu.ndolabale.entities.Payment;

import java.util.List;

public interface PaymentMapper {
    Payment paymentRequestToPayment(PaymentRequest paymentRequest);
    PaymentResponse paymentRequestToPaymentResponse(PaymentRequest paymentRequest);
    List<Payment> paymentRequestsToPaymentList(List<PaymentRequest> paymentRequests);
    List<PaymentResponse> paymentsToPaymentResponseList(List<Payment> payments);
}
