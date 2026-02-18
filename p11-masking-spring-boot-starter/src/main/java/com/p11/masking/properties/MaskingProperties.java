package com.p11.masking.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "p11.masking")
public class MaskingProperties {

    private boolean enabled = true;
    private List<String> fields;
    private String maskStyle = "FULL";
    private String maskCharacter = "*";

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public List<String> getFields() {
        return fields;
    }

    public void setFields(List<String> fields) {
        this.fields = fields;
    }

    public String getMaskStyle() {
        return maskStyle;
    }

    public void setMaskStyle(String maskStyle) {
        this.maskStyle = maskStyle;
    }

    public String getMaskCharacter() {
        return maskCharacter;
    }

    public void setMaskCharacter(String maskCharacter) {
        this.maskCharacter = maskCharacter;
    }
}