package com.tubuntu.ndolabale.mappers.impl;

import com.tubuntu.ndolabale.dtos.payment.PaymentRequest;
import com.tubuntu.ndolabale.dtos.payment.PaymentResponse;
import com.tubuntu.ndolabale.entities.Payment;
import com.tubuntu.ndolabale.mappers.PaymentMapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentMapperImpl implements PaymentMapper {
    protected ModelMapper modelMapper;

    public PaymentMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public Payment paymentRequestToPayment(PaymentRequest paymentRequest) {
        return this.modelMapper.map(paymentRequest, Payment.class);
    }

    @Override
    public PaymentResponse paymentRequestToPaymentResponse(PaymentRequest paymentRequest) {
        return this.modelMapper.map(paymentRequest, PaymentResponse.class);
    }

    @Override
    public List<Payment> paymentRequestsToPaymentList(List<PaymentRequest> paymentRequests) {
        return paymentRequests.stream().map(
                paymentRequest -> this.modelMapper.map(paymentRequest, Payment.class)
        ).toList();
    }

    @Override
    public List<PaymentResponse> paymentsToPaymentResponseList(List<Payment> payments) {
        return payments.stream().map(
                payment -> this.modelMapper.map(payment, PaymentResponse.class)
        ).toList();
    }
}
