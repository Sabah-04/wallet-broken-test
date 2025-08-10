package com.example.wallet;

import com.example.wallet.model.Wallet;
import com.example.wallet.service.WalletService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class WalletServiceIntegrationTest {

    @Autowired
    WalletService service;

    @Test
    void transferShouldMoveFunds() {
        Wallet a = service.createWallet("Alice");
        Wallet b = service.createWallet("Bob");

        service.deposit(a.getId(), new BigDecimal("100.00"));
        service.deposit(b.getId(), new BigDecimal("10.00"));

        service.transfer(a.getId(), b.getId(), new BigDecimal("25.00"));

        Wallet aAfter = service.getById(a.getId());
        Wallet bAfter = service.getById(b.getId());

        assertEquals(new BigDecimal("75.00"), aAfter.getBalance());
        assertEquals(new BigDecimal("35.00"), bAfter.getBalance());
    }
}
