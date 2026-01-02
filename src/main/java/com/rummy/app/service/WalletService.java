package com.rummy.app.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.rummy.app.entity.*; 
import com.rummy.app.repository.WalletRepository;

@Service
@Transactional
public class WalletService {
	private final WalletRepository repository;

    public WalletService(WalletRepository repository) {
        this.repository = repository;
    }

    public Wallet createWallet(Long userId) {

        Wallet wallet = new Wallet();
        wallet.setUserId(userId);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setBonusBalance(BigDecimal.ZERO);

        return repository.save(wallet);
    }


    public Wallet getWallet(Long userId) {
        return repository.findByUserId(userId);
    }

	public List<Wallet> getAllWallets() {
		        return repository.findAll();    
	}

   
    
	}



