package com.tubuntu.ndolabale.dtos.payment;

public record Items(
        String itemId,
        String particulars,
        int quantity,
        double subTotal,
        double unitCost
) {
}
