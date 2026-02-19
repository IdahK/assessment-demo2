package org.example.bankmaskingspringbootstarter.service;

import org.example.bankmaskingspringbootstarter.config.MaskedProperties;
import org.example.bankmaskingspringbootstarter.strategy.MaskingStrategy;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;

@Service
public class MaskingService {
    private final MaskedProperties maskedProperties;
    private final MaskingStrategy strategy;

    public MaskingService(MaskedProperties maskedProperties, MaskingStrategy strategy) {
        this.maskedProperties = maskedProperties;
        this.strategy = strategy;
    }

    public Object applyMasking(Object obj) {
        if (obj == null) return null;
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (maskedProperties.getFields().contains(field.getName())) {
                    field.setAccessible(true);
                    Object value = field.get(obj);
                    if (value instanceof String) {
                        field.set(obj, strategy.mask((String) value, maskedProperties.getMaskCharacter()));
                    }
                }
            }
        } catch (IllegalAccessException e) {
            // log error
        }
        return obj;
    }
}

