package com.p11.masking.strategies;

public class PartialMaskingStrategy implements MaskingStrategy {

    @Override
    public String mask(String value, char maskChar) {
        if (value == null) return null;

        if (value.contains("@")) {
            return maskEmail(value, maskChar);
        }

        if (value.length() <= 4) {
            return String.valueOf(maskChar).repeat(value.length());
        }

        String start = value.substring(0, 2);
        String end = value.substring(value.length() - 2);

        return start +
                String.valueOf(maskChar).repeat(value.length() - 4) +
                end;
    }

    private String maskEmail(String email, char maskChar) {
        String[] parts = email.split("@");
        String name = parts[0];
        String domain = parts[1];

        String visible = name.substring(0, Math.min(2, name.length()));
        String masked = String.valueOf(maskChar)
                .repeat(name.length() - visible.length());

        return visible + masked + "@" + domain;
    }
}