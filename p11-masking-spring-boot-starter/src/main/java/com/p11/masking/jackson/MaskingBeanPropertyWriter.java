package com.p11.masking.jackson;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.p11.masking.core.MaskingService;

import java.io.IOException;

public class MaskingBeanPropertyWriter extends BeanPropertyWriter {

    private final BeanPropertyWriter delegate;
    private final MaskingService maskingService;

    public MaskingBeanPropertyWriter(BeanPropertyWriter delegate, MaskingService maskingService) {
        super(delegate);
        this.delegate = delegate;
        this.maskingService = maskingService;
    }

    @Override
    public void serializeAsField(Object bean, JsonGenerator gen, SerializerProvider prov) throws Exception {
        Object value = delegate.get(bean);

        // Null safety
        if (value == null) {
            delegate.serializeAsField(bean, gen, prov);
            return;
        }

        String fieldName = delegate.getName();

        // Only mask configured fields (service decides)
        Object masked = maskingService.maskField(fieldName, value);

        // If not masked, delegate normal behavior
        if (masked == value) {
            delegate.serializeAsField(bean, gen, prov);
            return;
        }

        // Write masked value WITHOUT mutating original object
        gen.writeFieldName(fieldName);
        prov.defaultSerializeValue(masked, gen);
    }

    @Override
    public void serializeAsElement(Object bean, JsonGenerator gen, SerializerProvider prov) throws Exception {
        // For array/list element serialization cases
        Object value = delegate.get(bean);
        if (value == null) {
            delegate.serializeAsElement(bean, gen, prov);
            return;
        }

        String fieldName = delegate.getName();
        Object masked = maskingService.maskField(fieldName, value);

        if (masked == value) {
            delegate.serializeAsElement(bean, gen, prov);
            return;
        }

        prov.defaultSerializeValue(masked, gen);
    }
}
