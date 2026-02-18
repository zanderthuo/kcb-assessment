package com.p11.masking.strategies;

public class FullMaskingStrategy implements MaskingStrategy {

    @Override
    public String mask(String value, char maskChar) {
        if (value == null) return null;
        return String.valueOf(maskChar).repeat(value.length());
    }
}