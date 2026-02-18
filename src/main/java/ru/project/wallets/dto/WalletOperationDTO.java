package ru.project.wallets.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Class WalletOperationDTO.
 * @author Mustafa
 * @version 1.0.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WalletOperationDTO {
    @NotNull
    private UUID uuid;
    @NotNull
    private OperationType operationType;
    @Positive(message = "Number is positive")
    private double amount;
}
