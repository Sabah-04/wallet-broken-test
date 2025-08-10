package com.example.wallet.controller;

import com.example.wallet.model.Wallet;
import com.example.wallet.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Wallet> create(@RequestBody Map<String, String> body) {
        String owner = body.get("owner");
        Wallet created = service.createWallet(owner);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Wallet> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<Wallet> deposit(@PathVariable Long id, @RequestBody Map<String, String> body) {
        BigDecimal amt = new BigDecimal(body.get("amount"));
        return ResponseEntity.ok(service.deposit(id, amt));
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<Wallet> withdraw(@PathVariable Long id, @RequestBody Map<String, String> body) {
        BigDecimal amt = new BigDecimal(body.get("amount"));
        return ResponseEntity.ok(service.withdraw(id, amt));
    }

    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody Map<String, String> body) {
        Long from = Long.valueOf(body.get("from"));
        Long to = Long.valueOf(body.get("to"));
        BigDecimal amt = new BigDecimal(body.get("amount"));
        service.transfer(from, to, amt);
        return ResponseEntity.noContent().build();
    }
}
