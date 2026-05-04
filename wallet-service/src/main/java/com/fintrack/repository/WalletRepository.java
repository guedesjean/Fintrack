package com.fintrack.repository;

import com.fintrack.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    List<Wallet> findByUserIdAndActiveTrue(Long userId);
    Optional<Wallet> findByIdAndUserIdAndActiveTrue(Long id, Long userId);
}
