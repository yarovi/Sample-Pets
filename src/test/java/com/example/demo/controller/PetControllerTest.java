package com.example.demo.controller;

import com.example.demo.adapters.thirdparty.dto.PetDto;
import com.example.demo.adapters.thirdparty.dto.PetResponseDto;
import com.example.demo.adapters.thirdparty.mapper.PetMapper;
import com.example.demo.service.BusinessService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.mockito.Mockito.when;

/**
 * Tests unitarios para PetController.
 * Prueba la lógica del controlador sin necesidad de cargar todo el contexto de Spring.
 */
class PetControllerTest {

    private BusinessService businessService;
    private PetMapper petMapper;
    private PetController petController;

    @BeforeEach
    void setUp() {
        businessService = Mockito.mock(BusinessService.class);
        petMapper = Mockito.mock(PetMapper.class);
        petController = new PetController(businessService, petMapper);
    }

    @Test
    void testGetPet_happyPath() {
        // Arrange
        Long petId = 2L;
        PetDto petDto = new PetDto(petId, "Doggie", List.of(), List.of(), "available");
        PetResponseDto responseDto = new PetResponseDto(petId, "Doggie", "available");

        when(businessService.getPetById(petId)).thenReturn(petDto);
        when(petMapper.petDtoToPetResponseDto(petDto)).thenReturn(responseDto);

        // Act
        ResponseEntity<PetResponseDto> response = petController.getPet(petId);

        // Assert
        Assertions.assertNotNull(response);
        Assertions.assertEquals(200, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertEquals(petId, response.getBody().id());
        Assertions.assertEquals("Doggie", response.getBody().name());
        Assertions.assertEquals("available", response.getBody().status());
    }

    @Test
    void testGetPet_notFound() {
        // Arrange
        Long petId = 999L;
        when(businessService.getPetById(petId)).thenReturn(null);

        // Act
        ResponseEntity<PetResponseDto> response = petController.getPet(petId);

        // Assert
        Assertions.assertNotNull(response);
        Assertions.assertEquals(404, response.getStatusCode().value());
        Assertions.assertNull(response.getBody());
    }

    @Test
    void testGetPet_differentPet() {
        // Arrange
        Long petId = 5L;
        PetDto petDto = new PetDto(petId, "Kitty", List.of(), List.of(), "pending");
        PetResponseDto responseDto = new PetResponseDto(petId, "Kitty", "pending");

        when(businessService.getPetById(petId)).thenReturn(petDto);
        when(petMapper.petDtoToPetResponseDto(petDto)).thenReturn(responseDto);

        // Act
        ResponseEntity<PetResponseDto> response = petController.getPet(petId);

        // Assert
        Assertions.assertNotNull(response);
        Assertions.assertEquals(200, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        Assertions.assertEquals(petId, response.getBody().id());
        Assertions.assertEquals("Kitty", response.getBody().name());
        Assertions.assertEquals("pending", response.getBody().status());
    }
}
