package ru.project.wallets.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

/**
 * Class Wallet.
 * @author Mustafa
 * @version 1.0.
 */
@Entity
@Table(name = "wallets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "wallet_uuid", nullable = false, unique = true, length = 36)
    private UUID walletUUID;

    @Column(nullable = false)
    private double balance;

    /**
     * Method that compare 2 objects.
     * @param obj input object.
     * @return true if objects are equal or false.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Wallet wallet = (Wallet) obj;
        return (id.equals(wallet.id))
                && (walletUUID.equals(wallet.walletUUID))
                && (Math.abs(balance - wallet.balance) < 0.000001);
    }

    /**
     * Method that calculates object hash code.
     * @return hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, walletUUID, balance);
    }

    /**
     * Method toString().
     * @return Object in string expression.
     */
    @Override
    public String toString() {
        return "Wallet{"
                + "id=" + id
                + ", walletUUID=" + walletUUID
                + ", balance=" + balance
                + '}';
    }

}
