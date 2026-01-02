package com.rummy.app.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.rummy.app.entity.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {

    Wallet findByUserId(Long userId);
}
