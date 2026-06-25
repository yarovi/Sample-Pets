package com.example.demo.service.impl;

import com.example.demo.adapters.thirdparty.ThirdPartyClient;
import com.example.demo.adapters.thirdparty.dto.PetCreateRequest;
import com.example.demo.adapters.thirdparty.dto.PetCreateResponse;
import com.example.demo.adapters.thirdparty.dto.PetDto;
 
 
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.mockito.Mockito.when;

class BusinessServiceCreateTest {

    private ThirdPartyClient thirdPartyClient;
    private BusinessServiceImpl businessService;

    @BeforeEach
    void setUp() {
        thirdPartyClient = Mockito.mock(ThirdPartyClient.class);
        businessService = new BusinessServiceImpl(thirdPartyClient);
    }

    @Test
    void createPet_happyPath() {
        PetCreateRequest req = new PetCreateRequest(1001L, "Firulais", List.of("string"), "available");
        PetDto returned = new PetDto(1001L, "Firulais", List.of("string"), List.of(), "available");
        when(thirdPartyClient.createPet(Mockito.any())).thenReturn(returned);

        PetCreateResponse resp = businessService.createPet(req);
        Assertions.assertNotNull(resp);
        Assertions.assertEquals("available", resp.status());
        Assertions.assertEquals("Firulais", resp.name());
        Assertions.assertNotNull(resp.transactionId());
        Assertions.assertNotNull(resp.dateCreated());
    }

    @Test
    void createPet_thirdPartyError_propagates() {
        PetCreateRequest req = new PetCreateRequest(1002L, "Buddy", List.of(), "available");
        when(thirdPartyClient.createPet(Mockito.any())).thenThrow(new RuntimeException("timeout"));

        Assertions.assertThrows(RuntimeException.class, () -> businessService.createPet(req));
    }
}







