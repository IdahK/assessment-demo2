package org.example.bankmaskingspringbootstarter.strategy;


import org.example.bankmaskingspringbootstarter.utils.NullChecker;

/**
 * Applies Full Masking to the String value with the specified mask character
 */
public class FullMaskingStrategy implements MaskingStrategy{

    @Override
    public String mask(String value, char maskCharacter) {
        return NullChecker.isNullOrEmpty(value) ? value :
                String.valueOf(maskCharacter).repeat(
                        value.length()
                );
    }

}
