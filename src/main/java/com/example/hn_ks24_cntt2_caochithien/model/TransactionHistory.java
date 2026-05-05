package com.example.hn_ks24_cntt2_caochithien.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class TransactionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    BigDecimal amount;
    @ManyToOne
    @JoinColumn(name = "wallet_id")
    Wallet wallet;
}
