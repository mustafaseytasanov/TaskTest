package ru.project.wallets.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.project.wallets.dto.WalletDTO;
import ru.project.wallets.dto.WalletOperationDTO;
import ru.project.wallets.service.impl.WalletServiceImpl;

import java.util.UUID;

/**
 * Class WalletController.
 * @author Mustafa
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletServiceImpl walletService;

    /**
     * Constructor WalletController.
     * @param walletService wallet service.
     */
    public WalletController(WalletServiceImpl walletService) {
        this.walletService = walletService;
    }

    /**
     * Method that handle post-request.
     * @param walletOperationDTO JSON Body.
     * @return Code status and message.
     */
    @PostMapping("/wallet")
    public ResponseEntity<?> changeBalance(
            @Valid @RequestBody WalletOperationDTO walletOperationDTO) {
        int methodResult = walletService.changeBalance(walletOperationDTO);
        return switch (methodResult) {
            case 1 -> ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Wallet with UUID = "
                            + walletOperationDTO.getUuid()
                            + " is not found");
            case 2 -> ResponseEntity
                    .status(HttpStatus.OK)
                    .body(walletOperationDTO.getAmount() +
                            " rubles were deposited into the wallet "
                            + walletOperationDTO.getUuid());
            case 3 -> ResponseEntity
                    .status(HttpStatus.OK)
                    .body(walletOperationDTO.getAmount() +
                            " rubles were withdrawn from the wallet "
                            + walletOperationDTO.getUuid());
            case 4 -> ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Not enough balance");
            default -> ResponseEntity
                    .status(HttpStatus.OK)
                    .body("OK");
        };
    }

    /**
     * Method that handle get-request.
     * @param walletUUID Wallet UUID.
     * @return WalletDTO or null if object is not found.
     */
    @GetMapping("/wallets/{wallet_uuid}")
    public ResponseEntity<WalletDTO> getWalletBalance(
            @PathVariable("wallet_uuid") UUID walletUUID) {
        WalletDTO walletDTO = walletService.getWalletBalance(walletUUID);
        if (walletDTO == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(walletDTO, HttpStatus.OK);
    }
}
