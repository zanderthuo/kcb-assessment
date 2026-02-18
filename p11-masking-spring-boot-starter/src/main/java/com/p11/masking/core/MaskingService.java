package com.p11.masking.core;

import com.p11.masking.properties.MaskingProperties;
import com.p11.masking.strategies.*;

import java.util.HashSet;
import java.util.Set;

public class MaskingService {

    private final Set<String> fields;
    private final MaskingStrategy strategy;
    private final char maskChar;

    public MaskingService(MaskingProperties properties) {

        this.fields = new HashSet<>(properties.getFields());
        this.maskChar = properties.getMaskCharacter().charAt(0);

        MaskStyle style =
                MaskStyle.valueOf(properties.getMaskStyle());

        this.strategy = switch (style) {
            case FULL -> new FullMaskingStrategy();
            case PARTIAL -> new PartialMaskingStrategy();
            case LAST4 -> new Last4MaskingStrategy();
        };
    }

    public Object maskField(String fieldName, Object value) {

        if (value == null) return null;

        if (!fields.contains(fieldName)) {
            return value;
        }

        return strategy.mask(value.toString(), maskChar);
    }
}