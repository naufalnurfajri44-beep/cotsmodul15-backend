package com.labaku.backend.transaction.service;

import com.labaku.backend.common.exception.ResourceNotFoundException;
import com.labaku.backend.transaction.dto.TransactionRequest;
import com.labaku.backend.transaction.dto.TransactionResponse;
import com.labaku.backend.transaction.dto.TransactionSummaryResponse;
import com.labaku.backend.transaction.model.Transaction;
import com.labaku.backend.transaction.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Implementasi Service Layer (Modular Monolith).
 * Mengimplementasikan TransactionReader dan TransactionWriter (ISP)
 */
@Service
public class TransactionService implements TransactionReader, TransactionWriter {

    private final TransactionRepository repository;
    private final TransactionValidator validator;

    public TransactionService(TransactionRepository repository, TransactionValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponse> getAllTransactions(String type) {
        List<Transaction> results;
        if (type != null && !type.isBlank()) {
            String normalized = type.trim().toUpperCase();
            if (!validator.isValidType(normalized)) {
                throw new IllegalArgumentException("Filter type harus INCOME atau EXPENSE.");
            }
            results = repository.findByTransactionTypeOrderByTransactionDateDescIdDesc(normalized);
        } else {
            results = repository.findAllByOrderByTransactionDateDescIdDesc();
        }
        return results.stream().map(TransactionResponse::fromModel).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionResponse getTransactionById(Integer id) {
        Transaction tx = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaksi dengan ID " + id + " tidak ditemukan."));
        return TransactionResponse.fromModel(tx);
    }

    @Override
    @Transactional
    public TransactionResponse createTransaction(TransactionRequest request) {
        validator.validate(request);

        Transaction tx = new Transaction();
        applyRequest(tx, request);

        Transaction saved = repository.save(tx);
        return TransactionResponse.fromModel(saved);
    }

    @Override
    @Transactional
    public TransactionResponse updateTransaction(Integer id, TransactionRequest request) {
        validator.validate(request);

        Transaction tx = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaksi dengan ID " + id + " tidak ditemukan."));
        applyRequest(tx, request);

        Transaction updated = repository.save(tx);
        return TransactionResponse.fromModel(updated);
    }

    @Override
    @Transactional
    public void deleteTransaction(Integer id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Transaksi dengan ID " + id + " tidak ditemukan.");
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionSummaryResponse getSummary() {
        List<Transaction> all = repository.findAll();

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;

        for (Transaction tx : all) {
            if (TransactionValidator.TYPE_INCOME.equals(tx.getTransactionType())) {
                totalIncome = totalIncome.add(tx.getAmount());
            } else if (TransactionValidator.TYPE_EXPENSE.equals(tx.getTransactionType())) {
                totalExpense = totalExpense.add(tx.getAmount());
            }
        }

        BigDecimal balance = totalIncome.subtract(totalExpense);
        return new TransactionSummaryResponse(totalIncome, totalExpense, balance, all.size());
    }

    private void applyRequest(Transaction tx, TransactionRequest request) {
        tx.setTransactionDate(request.transactionDate());
        tx.setTransactionType(request.transactionType());
        tx.setCategory(request.category().trim());
        tx.setDescription(request.description() == null ? "" : request.description().trim());
        tx.setAmount(request.amount());
        tx.setPaymentMethod(request.paymentMethod().trim());
    }
}
