package com.labaku.backend.transaction.controller;

import com.labaku.backend.transaction.dto.TransactionRequest;
import com.labaku.backend.transaction.dto.TransactionResponse;
import com.labaku.backend.transaction.dto.TransactionSummaryResponse;
import com.labaku.backend.transaction.service.TransactionReader;
import com.labaku.backend.transaction.service.TransactionWriter;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionReader transactionReader;
    private final TransactionWriter transactionWriter;

    public TransactionController(TransactionReader transactionReader,
                                 TransactionWriter transactionWriter) {
        this.transactionReader = transactionReader;
        this.transactionWriter = transactionWriter;
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions(
            @RequestParam(required = false) String type
    ) {
        return ResponseEntity.ok(transactionReader.getAllTransactions(type));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(@PathVariable Integer id) {
        return ResponseEntity.ok(transactionReader.getTransactionById(id));
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request
    ) {
        TransactionResponse created = transactionWriter.createTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> updateTransaction(
            @PathVariable Integer id,
            @Valid @RequestBody TransactionRequest request
    ) {
        return ResponseEntity.ok(transactionWriter.updateTransaction(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Integer id) {
        transactionWriter.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<TransactionSummaryResponse> getSummary() {
        return ResponseEntity.ok(transactionReader.getSummary());
    }
}
