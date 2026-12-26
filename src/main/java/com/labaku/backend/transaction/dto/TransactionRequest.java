package com.labaku.backend.transaction.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequest(
        @NotNull(message = "Tanggal transaksi wajib diisi.")
        LocalDate transactionDate,

        @NotBlank(message = "Jenis transaksi wajib diisi.")
        @Pattern(regexp = "INCOME|EXPENSE", message = "Jenis transaksi harus INCOME atau EXPENSE.")
        String transactionType,

        @NotBlank(message = "Kategori wajib diisi.")
        @Size(max = 100, message = "Kategori maksimal 100 karakter.")
        String category,

        @Size(max = 255, message = "Deskripsi maksimal 255 karakter.")
        String description,

        @NotNull(message = "Nominal wajib diisi.")
        @DecimalMin(value = "0.01", message = "Nominal harus lebih besar dari nol.")
        BigDecimal amount,

        @NotBlank(message = "Metode pembayaran wajib diisi.")
        @Size(max = 50, message = "Metode pembayaran maksimal 50 karakter.")
        String paymentMethod
) {
}
