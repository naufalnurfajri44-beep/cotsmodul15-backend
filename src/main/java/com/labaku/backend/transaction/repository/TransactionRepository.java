 package com.labaku.backend.transaction.repository;

import com.labaku.backend.transaction.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    List<Transaction> findAllByOrderByTransactionDateDescIdDesc();

    List<Transaction> findByTransactionTypeOrderByTransactionDateDescIdDesc(String transactionType);
}
