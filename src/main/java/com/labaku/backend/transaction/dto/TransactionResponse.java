package com.labaku.backend.transaction.dto;

import com.labaku.backend.transaction.model.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionResponse(
        Integer id,
        LocalDate transactionDate,
        String transactionType,
        String category,
        String description,
        BigDecimal amount,
        String paymentMethod
) {
    public static TransactionResponse fromModel(Transaction tx) {
        return new TransactionResponse(
                tx.getId(),
                tx.getTransactionDate(),
                tx.getTransactionType(),
                tx.getCategory(),
                tx.getDescription(),
                tx.getAmount(),
                tx.getPaymentMethod()
        );
    }
}
