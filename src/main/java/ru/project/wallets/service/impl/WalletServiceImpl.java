package ru.project.wallets.service.impl;

import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.project.wallets.dto.OperationType;
import ru.project.wallets.dto.WalletDTO;
import ru.project.wallets.dto.WalletOperationDTO;
import ru.project.wallets.entity.Wallet;
import ru.project.wallets.repository.WalletRepository;
import ru.project.wallets.service.WalletService;

import java.util.Optional;
import java.util.UUID;

/**
 * Class WalletServiceImpl.
 * @author Mustafa
 * @version 1.0.
 */
@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    /**
     * Constructor WalletServiceImpl.
     * @param walletRepository wallet repository.
     */
    public WalletServiceImpl(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    /**
     * Business logic method.
     * @param walletOperationDTO walletOperationDTO.
     * @return int value.
     */
    @Transactional
    @Retryable(maxAttempts = 5)
    public int changeBalance(WalletOperationDTO walletOperationDTO) {
        UUID walletUUID = walletOperationDTO.getUuid();
        Optional<Wallet> wallet = walletRepository.findByWalletUUID(walletUUID);
        if (wallet.isEmpty()) {
            return 1;
        }
        Wallet wallet1 = wallet.get();
        OperationType operationType = walletOperationDTO.getOperationType();
        if (operationType == OperationType.DEPOSIT) {
            walletRepository.depositCash(wallet1.getId(),
                    walletOperationDTO.getAmount());
            return 2;
        }
        int amountOfUpdatedRows = walletRepository.withdrawCash(wallet1.getId(),
                walletOperationDTO.getAmount());
        if (amountOfUpdatedRows == 0) {
            return 4;
        }
        return 3;
    }

    /**
     * Business logic method.
     * @param walletUUID wallet tUUID.
     * @return walletDTO or null.
     */
    @Transactional(readOnly = true)
    public WalletDTO getWalletBalance(UUID walletUUID) {
        Optional<Wallet> wallet = walletRepository.findByWalletUUID(walletUUID);
        if (wallet.isPresent()) {
            WalletDTO walletDTO = new WalletDTO();
            walletDTO.setUuid(walletUUID);
            walletDTO.setBalance(wallet.get().getBalance());
            return walletDTO;
        }
        return null;
    }

}
