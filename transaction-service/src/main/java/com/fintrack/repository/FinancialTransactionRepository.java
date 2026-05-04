package com.fintrack.repository;

import com.fintrack.model.FinancialTransaction;
import com.fintrack.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FinancialTransactionRepository extends JpaRepository<FinancialTransaction, Long> {

    List<FinancialTransaction> findByUserIdAndTransactionDateBetweenOrderByTransactionDateDesc(
            Long userId,
            LocalDate startDate,
            LocalDate endDate
    );

    List<FinancialTransaction> findByUserIdAndTypeAndTransactionDateBetween(
            Long userId,
            TransactionType type,
            LocalDate startDate,
            LocalDate endDate
    );
}
