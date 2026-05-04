package com.fintrack.service;

import com.fintrack.dto.MonthlySummaryResponse;
import com.fintrack.dto.NotificationRequest;
import com.fintrack.dto.TransactionRequest;
import com.fintrack.dto.TransactionResponse;
import com.fintrack.dto.UpdateBalanceRequest;
import com.fintrack.exception.BusinessException;
import com.fintrack.model.FinancialTransaction;
import com.fintrack.model.TransactionType;
import com.fintrack.repository.FinancialTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final FinancialTransactionRepository repository;
    private final RestTemplate restTemplate;

    @Value("${services.wallet.url}")
    private String walletServiceUrl;

    @Value("${services.category.url}")
    private String categoryServiceUrl;

    @Value("${services.notification.url}")
    private String notificationServiceUrl;

    public TransactionResponse create(Long userId, String authHeader, TransactionRequest request) {
        validateWallet(authHeader, request.getWalletId());
        validateCategory(authHeader, request.getCategoryId());

        FinancialTransaction transaction = FinancialTransaction.builder()
                .userId(userId)
                .walletId(request.getWalletId())
                .categoryId(request.getCategoryId())
                .amount(request.getAmount())
                .type(request.getType())
                .transactionDate(request.getTransactionDate())
                .description(request.getDescription())
                .build();

        FinancialTransaction saved = repository.save(transaction);

        updateWalletBalance(authHeader, request);
        createNotification(userId, authHeader, saved);

        return toResponse(saved);
    }

    public List<TransactionResponse> findByPeriod(Long userId, LocalDate startDate, LocalDate endDate) {
        return repository.findByUserIdAndTransactionDateBetweenOrderByTransactionDateDesc(
                        userId,
                        startDate,
                        endDate
                )
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public MonthlySummaryResponse monthlySummary(Long userId, int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate start = yearMonth.atDay(1);
        LocalDate end = yearMonth.atEndOfMonth();

        List<FinancialTransaction> incomes =
                repository.findByUserIdAndTypeAndTransactionDateBetween(
                        userId,
                        TransactionType.INCOME,
                        start,
                        end
                );

        List<FinancialTransaction> expenses =
                repository.findByUserIdAndTypeAndTransactionDateBetween(
                        userId,
                        TransactionType.EXPENSE,
                        start,
                        end
                );

        BigDecimal totalIncome = incomes.stream()
                .map(FinancialTransaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = expenses.stream()
                .map(FinancialTransaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return MonthlySummaryResponse.builder()
                .month(yearMonth)
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .balance(totalIncome.subtract(totalExpense))
                .build();
    }

    private void validateWallet(String authHeader, Long walletId) {
        HttpEntity<Void> entity = new HttpEntity<>(headers(authHeader));

        ResponseEntity<String> response = restTemplate.exchange(
                walletServiceUrl + "/wallets/" + walletId,
                HttpMethod.GET,
                entity,
                String.class
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new BusinessException("Carteira inválida");
        }
    }

    private void validateCategory(String authHeader, Long categoryId) {
        HttpEntity<Void> entity = new HttpEntity<>(headers(authHeader));

        ResponseEntity<String> response = restTemplate.exchange(
                categoryServiceUrl + "/categories/" + categoryId,
                HttpMethod.GET,
                entity,
                String.class
        );

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new BusinessException("Categoria inválida");
        }
    }

    private void updateWalletBalance(String authHeader, TransactionRequest request) {
        UpdateBalanceRequest balanceRequest =
                new UpdateBalanceRequest(request.getAmount(), request.getType().name());

        HttpEntity<UpdateBalanceRequest> entity = new HttpEntity<>(balanceRequest, headers(authHeader));

        restTemplate.exchange(
                walletServiceUrl + "/wallets/" + request.getWalletId() + "/balance",
                HttpMethod.PUT,
                entity,
                String.class
        );
    }

    private void createNotification(Long userId, String authHeader, FinancialTransaction transaction) {
        String message = "Transação criada: " + transaction.getType() +
                " no valor de R$ " + transaction.getAmount();

        NotificationRequest notificationRequest = new NotificationRequest(userId, message);
        HttpEntity<NotificationRequest> entity = new HttpEntity<>(notificationRequest, headers(authHeader));

        try {
            restTemplate.exchange(
                    notificationServiceUrl + "/notifications",
                    HttpMethod.POST,
                    entity,
                    String.class
            );
        } catch (Exception ignored) {
            // Em produção, registrar log.
            // Aqui a transação não quebra se a notificação falhar.
        }
    }

    private HttpHeaders headers(String authHeader) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", authHeader);

        return headers;
    }

    private TransactionResponse toResponse(FinancialTransaction transaction) {
        return TransactionResponse.builder()
                .id(transaction.getId())
                .userId(transaction.getUserId())
                .walletId(transaction.getWalletId())
                .categoryId(transaction.getCategoryId())
                .amount(transaction.getAmount())
                .type(transaction.getType())
                .transactionDate(transaction.getTransactionDate())
                .description(transaction.getDescription())
                .build();
    }
}
