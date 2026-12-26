package org.koustav.payshield.service;

import org.koustav.payshield.entity.Wallet;
import org.koustav.payshield.entity.WalletStatus;
import org.koustav.payshield.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;


@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Wallet createWallet(Long userId) {
        Wallet wallet = new Wallet();

        wallet.setUserId(userId);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setStatus(WalletStatus.ACTIVE);
        wallet.setCreatedAt(Instant.now());

        return walletRepository.save(wallet);
    }

    public Wallet getWalletById(Long id) {
        Optional<Wallet> getWalletById = walletRepository.findById(id);

        if (getWalletById.isPresent()) {
            return getWalletById.get();
        }
        return null;


    }
}
