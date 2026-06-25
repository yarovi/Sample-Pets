package com.example.demo.adapters.thirdparty.feign;

import com.example.demo.adapters.thirdparty.dto.ThirdPartyErrorDto;
import com.example.demo.adapters.thirdparty.exception.ThirdPartyException;
import com.example.demo.adapters.thirdparty.exception.ThirdPartyNotFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
@Component
public class PetstoreErrorDecoder implements ErrorDecoder {

    private static final Logger log = LoggerFactory.getLogger(PetstoreErrorDecoder.class);
    private final ObjectMapper mapper;

    public PetstoreErrorDecoder(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public Exception decode(String methodKey, Response response) {
        String errorBody = extractBody(response);

        if (errorBody != null) {
            ThirdPartyErrorDto err = null;
            try {
                err = mapper.readValue(errorBody, ThirdPartyErrorDto.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }

            if (isNotFoundError(err, response)) {
                log.debug("Feign ErrorDecoder detectó not found: {}", err.message());
                return new ThirdPartyNotFoundException(err.code(),err.type(), err.message());
            }

            if (isBadRequestError(err, response)) {
                log.warn("Feign ErrorDecoder detectó bad request: {}", err.message());
                return new ThirdPartyException("Bad request: " + err.message());
            }

        }

        String errorMsg = String.format("Error en cliente Feign: status %d, method: %s",
                response.status(), methodKey);
        log.error(errorMsg);
        return new ThirdPartyException(errorMsg);
    }

    private String extractBody(Response response) {
        if (response.body() == null) {
            return null;
        }

        try (InputStream inputStream = response.body().asInputStream()) {
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            log.warn("Error al leer body de respuesta: {}", e.getMessage());
            return null;
        }
    }

    private boolean isNotFoundError(ThirdPartyErrorDto err, Response response) {
        return response.status() == 404;
    }

    private boolean isBadRequestError(ThirdPartyErrorDto err, Response response) {
        return response.status() == 400 ||
                (err != null && err.code() == 400);
    }
}