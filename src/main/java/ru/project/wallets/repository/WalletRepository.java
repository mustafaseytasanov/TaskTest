package ru.project.wallets.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.project.wallets.entity.Wallet;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository WalletRepository.
 * @author Mustafa
 * @version 1.0.
 */
@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
    /**
     * Method for finding Wallet object.
     * @param uuid uuid.
     * @return Optional value of Wallet.
     */
    Optional<Wallet> findByWalletUUID(UUID uuid);

    /**
     * Method for depositing money.
     * @param id wallet id.
     * @param amount amount.
     */
    @Modifying
    @Query("UPDATE Wallet w SET w.balance = w.balance + :amount " +
            "WHERE w.id = :id")
    void depositCash(@Param("id") Long id, @Param("amount") double amount);
    /**
     * Method for withdrawing money.
     * @param id wallet id.
     * @param amount amount.
     * @return 0 - not enough money else success.
     */
    @Modifying
    @Query("UPDATE Wallet w SET w.balance = w.balance - :amount " +
            "WHERE w.id = :id AND (w.balance - :amount >= 0)")
    int withdrawCash(@Param("id") Long id, @Param("amount") double amount);
}
