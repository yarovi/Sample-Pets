package com.example.demo.controller;

import com.example.demo.adapters.thirdparty.dto.PetDto;
import com.example.demo.adapters.thirdparty.dto.PetResponseDto;
import com.example.demo.adapters.thirdparty.mapper.PetMapper;
import com.example.demo.service.BusinessService;
import com.example.demo.adapters.thirdparty.dto.PetCreateRequest;
import com.example.demo.adapters.thirdparty.dto.PetCreateResponse;
import com.example.demo.exception.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private static final Logger log = LoggerFactory.getLogger(PetController.class);

    private final BusinessService businessService;
    private final PetMapper petMapper;

    public PetController(BusinessService businessService, PetMapper petMapper) {
        this.businessService = businessService;
        this.petMapper = petMapper;
    }

    @GetMapping("/{petId}")
    public ResponseEntity<PetResponseDto> getPet(@PathVariable Long petId) {
        log.debug("PetController: recibir petición para petId={}", petId);
        PetDto pet = businessService.getPetById(petId);
        if (pet == null) {
            log.warn("Pet no encontrada para petId={}", petId);
            return ResponseEntity.notFound().build();
        }
        PetResponseDto response = petMapper.petDtoToPetResponseDto(pet);
        log.info("Devolviendo respuesta para petId={}: id={}, name={}, status={}", petId, response.id(), response.name(), response.status());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PetCreateResponse> createPet(@org.springframework.web.bind.annotation.RequestBody PetCreateRequest request) {
        log.debug("PetController: recibir petición de creación: {}", request);
        // validación básica
        if (request == null || request.id() == null || request.name() == null || request.name().isBlank() || request.status() == null || request.status().isBlank()) {
            throw new BadRequestException("Parámetros inválidos en la petición");
        }
        PetCreateResponse resp = businessService.createPet(request);
        return ResponseEntity.ok(resp);
    }
}

