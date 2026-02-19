package org.example.bankmaskingspringbootstarter.strategy;

import org.example.bankmaskingspringbootstarter.utils.NullChecker;

/**
 * Applies Partial Masking to String value with specified masking character
 * It checks the length of the String value
 * String value of length 0 to 3 are considered to short to mask
 * For length 4, only the 1st character is visible
 * For length less than or equal to   8, the first two characters are shown and the rest are masked
 * For length greater than  8, the first and last two characters are shown and the middle characters are masked
 */
public class PartialMaskingStrategy implements MaskingStrategy{
    @Override
    public String mask(String value, char maskCharacter) {
        if (NullChecker.isNullOrEmpty(value))
            return value;
        int length = value.length();
        if (length < 4) { // Too short to mask for example I*, C**
            return value;
        } else if (length == 4) { // for length = 4, mask the last 3, show first character e.g L***
            String prefix = value.substring(0, 1);
            String masked = String.valueOf(maskCharacter).repeat(length - 1);
            return  prefix + masked;
        }else if (length <= 8) {  // for length within range 4-8 , show first 2 characters then mask the rest e.g COMPANY is C0*****,
            String prefix = value.substring(0, 2);
            String masked = String.valueOf(maskCharacter).repeat(length - 2);
            return prefix + masked;
        } else {  // for length greater than 8, I first show the first 2 characters, mask the middle and show the last 2
            String prefix = value.substring(0, 2);
            String suffix = value.substring(length - 2);
            String masked = String.valueOf(maskCharacter).repeat(length - 4);
            return prefix + masked + suffix;
        }
    }
}
