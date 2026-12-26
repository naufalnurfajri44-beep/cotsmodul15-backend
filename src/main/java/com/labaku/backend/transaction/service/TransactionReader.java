package com.labaku.backend.transaction.service;

import com.labaku.backend.transaction.dto.TransactionResponse;
import com.labaku.backend.transaction.dto.TransactionSummaryResponse;

import java.util.List;

/**
 * Interface Segregation Principle
 */
public interface TransactionReader {

    List<TransactionResponse> getAllTransactions(String type);

    TransactionResponse getTransactionById(Integer id);

    TransactionSummaryResponse getSummary();
}
