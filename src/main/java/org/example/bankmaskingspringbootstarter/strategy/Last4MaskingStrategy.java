package org.example.bankmaskingspringbootstarter.strategy;


import org.example.bankmaskingspringbootstarter.utils.NullChecker;
import org.springframework.stereotype.Component;

/**
 * This strategy masks all characters except the last 4 within a String value with the specified mask character
 * If the String value is empty or has a length less than 4, the original value is returned
 */
public class Last4MaskingStrategy implements MaskingStrategy{
    @Override
    public String mask(String value, char maskCharacter) {
        return NullChecker.isNullOrEmpty(value) || value.trim().length() <= 4  ?  value :
                String.valueOf(maskCharacter).repeat(value.length() - 4) + value.substring(value.length() -4);
    }

}
