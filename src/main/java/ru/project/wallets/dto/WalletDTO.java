package ru.project.wallets.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Class WalletDTO.
 * @author Mustafa
 * @version 1.0.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WalletDTO {
    private UUID uuid;
    private double balance;
}
