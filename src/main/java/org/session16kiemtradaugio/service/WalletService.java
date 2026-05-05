package org.session16kiemtradaugio.service;

import org.session16kiemtradaugio.entity.Wallet;
import org.session16kiemtradaugio.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepo;

    // 1. Transfer money
    @Transactional
    public void transferMoney(Long fromId, Long toId, BigDecimal amount) {

        Wallet from = walletRepo.findById(fromId).orElseThrow();
        Wallet to = walletRepo.findById(toId).orElseThrow();

        // Trừ tiền ví A
        from.setBalance(from.getBalance().subtract(amount));

        // GIẢ LẬP LỖI
        if (true) {
            throw new RuntimeException("Lỗi hệ thống!");
        }

        // Cộng tiền ví B
        to.setBalance(to.getBalance().add(amount));

        walletRepo.save(from);
        walletRepo.save(to);
    }

    // 2. Log độc lập
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
        // giả lập lưu DB
    }
}
