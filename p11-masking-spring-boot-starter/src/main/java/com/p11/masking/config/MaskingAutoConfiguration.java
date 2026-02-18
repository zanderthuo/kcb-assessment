package com.p11.masking.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.p11.masking.core.MaskingService;
import com.p11.masking.jackson.MaskingJacksonModule;
import com.p11.masking.properties.MaskingProperties;
import com.p11.masking.utils.MaskingJson;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.jackson.JsonComponentModule;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(MaskingProperties.class)
@ConditionalOnProperty(prefix = "p11.masking", name = "enabled", havingValue = "true")
public class MaskingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public MaskingService maskingService(MaskingProperties properties) {
        return new MaskingService(properties);
    }

    @Bean
    @ConditionalOnMissingBean
    public MaskingJacksonModule maskingJacksonModule(MaskingService maskingService) {
        return new MaskingJacksonModule(maskingService);
    }

    @Bean
    @ConditionalOnMissingBean
    public MaskingJson maskingJson(
            com.fasterxml.jackson.databind.ObjectMapper objectMapper
    ) {
        return new MaskingJson(objectMapper);
    }

}