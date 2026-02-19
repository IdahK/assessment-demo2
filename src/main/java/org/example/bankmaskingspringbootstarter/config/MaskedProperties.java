package org.example.bankmaskingspringbootstarter.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "p11.masking")
@Setter
@Getter
public class MaskedProperties {
    private boolean enabled;
    private List<String> fields = new ArrayList<>();
    private char maskCharacter = '*';
    private MaskStyle maskStyle = MaskStyle.PARTIAL;

    public enum MaskStyle { FULL, PARTIAL, LAST4 }

}
