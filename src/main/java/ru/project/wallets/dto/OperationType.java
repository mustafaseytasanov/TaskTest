package ru.project.wallets.dto;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Enum OperationType.
 * @author Mustafa
 * @version 1.0.
 */
public enum OperationType {
    DEPOSIT,
    WITHDRAW;

    /**
     * Method that convert value to upper case.
     * @param value value.
     * @return Value in upper case.
     */
    @JsonCreator
    public static OperationType fromString(String value) {
        return OperationType.valueOf(value.toUpperCase());
    }
}
