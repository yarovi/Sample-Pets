package com.example.demo.adapters.thirdparty.mapper;

import com.example.demo.adapters.thirdparty.dto.PetDto;
import com.example.demo.adapters.thirdparty.dto.PetResponseDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Tests unitarios para el mapper PetMapper.
 * Usa Mappers.getMapper() para obtener la implementación generada por MapStruct.
 */
class PetMapperTest {

    private PetMapper petMapper;

    @BeforeEach
    void setUp() {
        petMapper = Mappers.getMapper(PetMapper.class);
    }

    @Test
    void testMapPetDtoToResponseDto_happyPath() {
        // Arrange
        PetDto petDto = new PetDto(2L, "Doggie", List.of("photo1.jpg"), List.of(), "available");

        // Act
        PetResponseDto result = petMapper.petDtoToPetResponseDto(petDto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2L, result.id());
        Assertions.assertEquals("Doggie", result.name());
        Assertions.assertEquals("available", result.status());
    }

    @Test
    void testMapPetDtoToResponseDto_differentStatus() {
        // Arrange
        PetDto petDto = new PetDto(5L, "Cat", List.of(), List.of(), "sold");

        // Act
        PetResponseDto result = petMapper.petDtoToPetResponseDto(petDto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(5L, result.id());
        Assertions.assertEquals("Cat", result.name());
        Assertions.assertEquals("sold", result.status());
    }

    @Test
    void testMapPetDtoToResponseDto_nullName() {
        // Arrange
        PetDto petDto = new PetDto(10L, null, List.of(), List.of(), "available");

        // Act
        PetResponseDto result = petMapper.petDtoToPetResponseDto(petDto);

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertEquals(10L, result.id());
        Assertions.assertNull(result.name());
        Assertions.assertEquals("available", result.status());
    }
}




