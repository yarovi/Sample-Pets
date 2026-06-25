package com.example.demo.adapters.thirdparty.feign;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PetstoreFeignConfig {

    @Bean
    public ErrorDecoder errorDecoder(ObjectMapper mapper) {
        return new PetstoreErrorDecoder(mapper);
    }
}

