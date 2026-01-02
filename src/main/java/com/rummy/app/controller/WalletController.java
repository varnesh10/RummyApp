package com.rummy.app.controller;

 
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.rummy.app.Dto.CreateWalletRequest;
import com.rummy.app.entity.Wallet;
import com.rummy.app.service.WalletService;
@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Wallet create(@RequestBody CreateWalletRequest request) {
        return service.createWallet(request.getUserId());
    }


    @GetMapping("/{userId}")
    public Wallet get(@PathVariable Long userId) {
        return service.getWallet(userId);
    }
    
    @GetMapping("/all")
    public List<Wallet> getWallets(){
    	return service.getAllWallets();
    }
}
