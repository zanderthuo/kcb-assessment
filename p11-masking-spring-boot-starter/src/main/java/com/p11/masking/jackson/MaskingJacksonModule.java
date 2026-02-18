package com.p11.masking.jackson;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.p11.masking.core.MaskingService;

public class MaskingJacksonModule extends SimpleModule {

    public MaskingJacksonModule(MaskingService maskingService) {
        super("p11-masking-module", Version.unknownVersion());
        setSerializerModifier(new MaskingBeanSerializerModifier(maskingService));
    }
}
