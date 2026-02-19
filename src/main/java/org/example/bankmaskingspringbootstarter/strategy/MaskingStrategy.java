package org.example.bankmaskingspringbootstarter.strategy;

public interface MaskingStrategy {

    /**
     * Defines the masking strategy
     * @param value String to be masked
     * @param maskCharacter Character to mask the secret value
     * @return the masked value
     */
    String mask(String value, char maskCharacter);
}
