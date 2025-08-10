package com.example.wallet.service;

import com.example.wallet.exception.InsufficientFundsException;
import com.example.wallet.exception.WalletNotFoundException;
import com.example.wallet.model.Wallet;
import com.example.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository repo;

    public WalletService(WalletRepository repo) {
        this.repo = repo;
    }

    public Wallet createWallet(String owner) {
        Wallet w = new Wallet(owner);
        return repo.save(w);
    }

    public Wallet getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new WalletNotFoundException("Wallet not found: " + id));
    }

    public Wallet deposit(Long id, BigDecimal amount) {
        Wallet w = getById(id);
        w.setBalance(w.getBalance().add(amount));
        return repo.save(w);
    }

    public Wallet withdraw(Long id, BigDecimal amount) {
        Wallet w = getById(id);
        if (w.getBalance().compareTo(amount) <= 0) {
            throw new InsufficientFundsException("Not enough funds.");
        }
        w.setBalance(w.getBalance().subtract(amount));
        return repo.save(w);
    }

    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        withdraw(toId, amount);
        deposit(fromId, amount);
    }
}
