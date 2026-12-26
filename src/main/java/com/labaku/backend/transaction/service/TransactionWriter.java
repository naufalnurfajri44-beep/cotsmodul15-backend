package com.labaku.backend.transaction.service;

import com.labaku.backend.transaction.dto.TransactionRequest;
import com.labaku.backend.transaction.dto.TransactionResponse;

/**
 * Interface Segregation Principle (ISP):
 * Kontrak khusus operasi tulis transaksi (tambah, ubah, hapus).
 */
public interface TransactionWriter {

    TransactionResponse createTransaction(TransactionRequest request);

    TransactionResponse updateTransaction(Integer id, TransactionRequest request);

    void deleteTransaction(Integer id);
}
