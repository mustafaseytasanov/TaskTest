package ru.project.wallets.service;

import ru.project.wallets.dto.WalletDTO;
import ru.project.wallets.dto.WalletOperationDTO;

import java.util.UUID;

/**
 * Interface WalletService.
 * @author Mustafa
 * @version 1.0.
 */
public interface WalletService {
    /**
     * Business logic abstract method.
     * @param walletOperationDTO walletOperationDTO.
     * @return int value.
     */
    int changeBalance(WalletOperationDTO walletOperationDTO);
    /**
     * Business logic abstract method.
     * @param walletUUID wallet tUUID.
     * @return walletDTO or null.
     */
    WalletDTO getWalletBalance(UUID walletUUID);
}
