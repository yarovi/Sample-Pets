package com.example.demo.adapters.thirdparty.feign;

import com.example.demo.adapters.thirdparty.exception.ThirdPartyException;
import com.example.demo.adapters.thirdparty.exception.ThirdPartyNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Collections;

class PetstoreErrorDecoderTest {

    private PetstoreErrorDecoder decoder;
    private ObjectMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new ObjectMapper();
        decoder = new PetstoreErrorDecoder(mapper);
    }

    @Test
    void decode_shouldReturnNotFoundException_whenBodyContainsPetNotFound() {
        // Given
        String body = "{\"code\":1,\"type\":\"error\",\"message\":\"Pet not found\"}";
        Response response = createResponse(404, body);

        // When
        Exception ex = decoder.decode("getPetById", response);

        // Then
        Assertions.assertInstanceOf(ThirdPartyNotFoundException.class, ex);
        Assertions.assertEquals("Pet not found", ex.getMessage());
    }

    @Test
    void decode_shouldReturnThirdPartyException_whenBodyDoesNotContainPetNotFound() {
        // Given
        String body = "{\"code\":500,\"type\":\"error\",\"message\":\"Internal server error\"}";
        Response response = createResponse(500, body);

        // When
        Exception ex = decoder.decode("getPetById", response);

        // Then
        Assertions.assertInstanceOf(ThirdPartyException.class, ex);
        Assertions.assertTrue(ex.getMessage().contains("status 500"));
    }

    @Test
    void decode_shouldReturnBadRequestException_whenStatusCodeIs400() {
        // Given
        String body = "{\"code\":400,\"type\":\"error\",\"message\":\"Bad request\"}";
        Response response = createResponse(400, body);

        // When
        Exception ex = decoder.decode("getPetById", response);

        // Then
        Assertions.assertInstanceOf(ThirdPartyException.class, ex);
        Assertions.assertTrue(ex.getMessage().contains("Bad request"));
    }

    private Response createResponse(int status, String body) {
        return Response.builder()
                .status(status)
                .reason(status == 404 ? "Not Found" : "Error")
                .headers(Collections.emptyMap())
                .body(body, StandardCharsets.UTF_8)
                .request(
                        feign.Request.create(
                                feign.Request.HttpMethod.GET,
                                "/test",
                                Collections.emptyMap(),
                                null,
                                StandardCharsets.UTF_8,
                                null
                        )
                )
                .build();
    }
}