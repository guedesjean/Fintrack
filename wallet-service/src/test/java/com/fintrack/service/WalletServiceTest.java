package com.fintrack.service;

import com.fintrack.dto.WalletRequest;
import com.fintrack.dto.WalletResponse;
import com.fintrack.model.Wallet;
import com.fintrack.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WalletServiceTest {

    @Mock
    private WalletRepository repository;

    @InjectMocks
    private WalletService service;

    @Test
    void create_shouldCreateWalletSuccessfully() {
        WalletRequest request = new WalletRequest();
        request.setName("Conta Corrente");
        request.setInitialBalance(new BigDecimal("100.00"));

        Wallet saved = Wallet.builder()
                .id(1L)
                .userId(1L)
                .name("Conta Corrente")
                .initialBalance(new BigDecimal("100.00"))
                .currentBalance(new BigDecimal("100.00"))
                .active(true)
                .build();

        when(repository.save(any(Wallet.class))).thenReturn(saved);

        WalletResponse response = service.create(1L, request);

        assertEquals("Conta Corrente", response.getName());
        assertEquals(new BigDecimal("100.00"), response.getCurrentBalance());
    }
}
