package com.example.hn_ks24_cntt2_caochithien.service;

import com.example.hn_ks24_cntt2_caochithien.model.Wallet;
import com.example.hn_ks24_cntt2_caochithien.repository.TransactionHistoryRepository;
import com.example.hn_ks24_cntt2_caochithien.repository.WalletRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final TransactionHistoryRepository transactionHistoryRepository;
    private final WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        Wallet fromWallet = walletRepository.findById(fromWalletId).get();
        Wallet toWallet = walletRepository.findById(toWalletId).get();

    }

    public void saveSystemLog(String message) {

    }
}
