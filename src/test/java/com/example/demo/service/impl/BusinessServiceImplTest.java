package com.example.demo.service.impl;

import com.example.demo.adapters.thirdparty.ThirdPartyClient;
import com.example.demo.adapters.thirdparty.dto.PetDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.mockito.Mockito.when;

/**
 * Tests unitarios para BusinessServiceImpl.
 */
class BusinessServiceImplTest {

    private ThirdPartyClient thirdPartyClient;
    private BusinessServiceImpl businessService;

    @BeforeEach
    void setUp() {
        thirdPartyClient = Mockito.mock(ThirdPartyClient.class);
        businessService = new BusinessServiceImpl(thirdPartyClient);
    }

    @Test
    void testGetPetById_happyPath() {
        // Arrange
        Long petId = 2L;
        PetDto expected = new PetDto(petId, "Doggie", List.of(), List.of(), "available");
        when(thirdPartyClient.getPetById(petId)).thenReturn(expected);

        // Act
        PetDto result = businessService.getPetById(petId);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(petId, result.id());
        Assertions.assertEquals("Doggie", result.name());
        Assertions.assertEquals("available", result.status());
    }

    @Test
    void testGetPetById_differentPet() {
        // Arrange
        Long petId = 5L;
        PetDto expected = new PetDto(petId, "Kitty", List.of(), List.of(), "pending");
        when(thirdPartyClient.getPetById(petId)).thenReturn(expected);

        // Act
        PetDto result = businessService.getPetById(petId);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(petId, result.id());
        Assertions.assertEquals("Kitty", result.name());
        Assertions.assertEquals("pending", result.status());
    }
}

