package com.fintrack.service;

import com.fintrack.dto.UpdateBalanceRequest;
import com.fintrack.dto.WalletRequest;
import com.fintrack.dto.WalletResponse;
import com.fintrack.exception.BusinessException;
import com.fintrack.exception.ResourceNotFoundException;
import com.fintrack.model.Wallet;
import com.fintrack.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository repository;

    public WalletResponse create(Long userId, WalletRequest request) {
        Wallet wallet = Wallet.builder()
                .userId(userId)
                .name(request.getName())
                .initialBalance(request.getInitialBalance())
                .currentBalance(request.getInitialBalance())
                .active(true)
                .build();

        return toResponse(repository.save(wallet));
    }

    public List<WalletResponse> findAll(Long userId) {
        return repository.findByUserIdAndActiveTrue(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public WalletResponse findById(Long userId, Long id) {
        return repository.findByIdAndUserIdAndActiveTrue(id, userId)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Carteira não encontrada"));
    }

    public WalletResponse update(Long userId, Long id, WalletRequest request) {
        Wallet wallet = getWallet(userId, id);

        wallet.setName(request.getName());
        wallet.setInitialBalance(request.getInitialBalance());

        return toResponse(repository.save(wallet));
    }

    public void delete(Long userId, Long id) {
        Wallet wallet = getWallet(userId, id);

        wallet.setActive(false);
        repository.save(wallet);
    }

    public WalletResponse updateBalance(Long userId, Long id, UpdateBalanceRequest request) {
        Wallet wallet = getWallet(userId, id);

        if ("INCOME".equalsIgnoreCase(request.getType())) {
            wallet.setCurrentBalance(wallet.getCurrentBalance().add(request.getAmount()));
        } else if ("EXPENSE".equalsIgnoreCase(request.getType())) {
            BigDecimal newBalance = wallet.getCurrentBalance().subtract(request.getAmount());
            wallet.setCurrentBalance(newBalance);
        } else {
            throw new BusinessException("Tipo de transação inválido");
        }

        return toResponse(repository.save(wallet));
    }

    private Wallet getWallet(Long userId, Long id) {
        return repository.findByIdAndUserIdAndActiveTrue(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Carteira não encontrada"));
    }

    private WalletResponse toResponse(Wallet wallet) {
        return WalletResponse.builder()
                .id(wallet.getId())
                .userId(wallet.getUserId())
                .name(wallet.getName())
                .initialBalance(wallet.getInitialBalance())
                .currentBalance(wallet.getCurrentBalance())
                .build();
    }
}
