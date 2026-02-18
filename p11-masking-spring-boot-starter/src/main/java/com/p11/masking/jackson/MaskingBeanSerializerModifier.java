package com.p11.masking.jackson;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;
import com.p11.masking.core.MaskingService;

import java.util.ArrayList;
import java.util.List;

public class MaskingBeanSerializerModifier extends BeanSerializerModifier {

    private final MaskingService maskingService;

    public MaskingBeanSerializerModifier(MaskingService maskingService) {
        this.maskingService = maskingService;
    }

    @Override
    public List<BeanPropertyWriter> changeProperties(
            SerializationConfig config,
            BeanDescription beanDesc,
            List<BeanPropertyWriter> beanProperties
    ) {
        List<BeanPropertyWriter> writers = new ArrayList<>(beanProperties.size());
        for (BeanPropertyWriter writer : beanProperties) {
            writers.add(new MaskingBeanPropertyWriter(writer, maskingService));
        }
        return writers;
    }
}
