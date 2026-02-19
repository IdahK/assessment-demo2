package org.example.bankmaskingspringbootstarter.config;

import org.example.bankmaskingspringbootstarter.aspect.LoggingAspect;
import org.example.bankmaskingspringbootstarter.service.MaskingService;
import org.example.bankmaskingspringbootstarter.strategy.FullMaskingStrategy;
import org.example.bankmaskingspringbootstarter.strategy.Last4MaskingStrategy;
import org.example.bankmaskingspringbootstarter.strategy.MaskingStrategy;
import org.example.bankmaskingspringbootstarter.strategy.PartialMaskingStrategy;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
@ConditionalOnProperty(prefix = "p11.masking", name = "enabled", havingValue = "true")
public class MaskingConfiguration {

    @Bean
    public MaskingStrategy maskingStrategy(MaskedProperties properties) {
        return switch (properties.getMaskStyle()) {
            case FULL -> new FullMaskingStrategy();
            case LAST4 -> new Last4MaskingStrategy();
            default -> new PartialMaskingStrategy();
        };
    }

    @Bean
    public MaskingService maskingService(MaskedProperties maskedProperties, MaskingStrategy maskingStrategy) {
        return new MaskingService(maskedProperties, maskingStrategy);
    }

    @Bean
    public LoggingAspect loggingAspect(MaskingService maskingService) {
        return new LoggingAspect(maskingService);
    }
}
