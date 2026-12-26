package com.labaku.backend.transaction.service;

import com.labaku.backend.transaction.dto.TransactionRequest;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Single Responsibility Principle (SRP):
 * Khusus memvalidasi aturan bisnis transaksi sebelum disimpan
 */
@Component
public class TransactionValidator {

    public static final String TYPE_INCOME = "INCOME";
    public static final String TYPE_EXPENSE = "EXPENSE";

    public void validate(TransactionRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Transaksi tidak boleh kosong.");
        }
        if (request.transactionDate() == null) {
            throw new IllegalArgumentException("Tanggal transaksi wajib diisi.");
        }
        if (!isValidType(request.transactionType())) {
            throw new IllegalArgumentException("Jenis transaksi harus INCOME atau EXPENSE.");
        }
        if (request.category() == null || request.category().isBlank()) {
            throw new IllegalArgumentException("Kategori wajib diisi.");
        }
        if (request.amount() == null || request.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Nominal harus lebih besar dari nol.");
        }
        if (request.paymentMethod() == null || request.paymentMethod().isBlank()) {
            throw new IllegalArgumentException("Metode pembayaran wajib diisi.");
        }
    }

    public boolean isValidType(String type) {
        return TYPE_INCOME.equals(type) || TYPE_EXPENSE.equals(type);
    }
}
