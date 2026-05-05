package com.example.hn_ks24_cntt2_caochithien.repository;

import com.example.hn_ks24_cntt2_caochithien.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
}
