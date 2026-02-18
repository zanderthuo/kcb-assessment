package com.p11.masking.strategies;

public class Last4MaskingStrategy implements MaskingStrategy {

    @Override
    public String mask(String value, char maskChar) {
        if (value == null) return null;

        int len = value.length();
        if (len <= 4) {
            return String.valueOf(maskChar).repeat(len);
        }

        String last4 = value.substring(len - 4);
        return String.valueOf(maskChar).repeat(len - 4) + last4;
    }
}