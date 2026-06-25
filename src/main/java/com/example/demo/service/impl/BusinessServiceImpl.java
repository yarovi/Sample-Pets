package com.example.demo.service.impl;

import com.example.demo.adapters.thirdparty.ThirdPartyClient;
import com.example.demo.adapters.thirdparty.dto.PetDto;
import com.example.demo.adapters.thirdparty.dto.PetCreateRequest;
import com.example.demo.adapters.thirdparty.dto.PetCreateResponse;
 
import com.example.demo.service.BusinessService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Implementación de BusinessService que orquesta adaptadores.
 */
@Service
public class BusinessServiceImpl implements BusinessService {

    private static final Logger log = LoggerFactory.getLogger(BusinessServiceImpl.class);

    private final ThirdPartyClient thirdPartyClient;
    // no usamos MapStruct en este flujo para evitar dependencias en tiempo de build de los tests

    public BusinessServiceImpl(ThirdPartyClient thirdPartyClient) {
        this.thirdPartyClient = thirdPartyClient;
    }

    @Override
    public PetDto getPetById(Long id) {
        log.debug("BusinessService: solicitando pet id={}", id);

        PetDto pet = thirdPartyClient.getPetById(id);
        log.info("Resultado del adaptador para id={} -> {}", id, pet == null ? "null" : pet.name());
        return pet;
    }

    @Override
    public PetCreateResponse createPet(PetCreateRequest request) {
        log.debug("BusinessService: creando pet: {}", request);
        // Construir PetDto directamente a partir de la request
        PetDto toCreate = new PetDto(request.id(), request.name(), request.photoUrls(), java.util.List.of(), request.status());
        PetDto created = thirdPartyClient.createPet(toCreate);
        // construir respuesta local
        String transactionId = java.util.UUID.randomUUID().toString();
        String dateCreated = java.time.Instant.now().toString();
        PetCreateResponse resp = new PetCreateResponse(transactionId, dateCreated, created.status(), created.name());
        log.info("Pet creado: transactionId={}, id={}, name={}", transactionId, created.id(), created.name());
        return resp;
    }

    // Fallback methods para resiliencia
    public PetDto getPetByIdFallback(Long id, Exception ex) {
        log.error("Fallback: No se pudo obtener pet id={}, error: {}", id, ex.getMessage());
        throw new com.example.demo.adapters.thirdparty.exception.ThirdPartyException("Servicio no disponible. Por favor intente más tarde.");
    }

    public PetCreateResponse createPetFallback(PetCreateRequest request, Exception ex) {
        log.error("Fallback: No se pudo crear pet: {}, error: {}", request, ex.getMessage());
        throw new com.example.demo.adapters.thirdparty.exception.ThirdPartyException("Servicio no disponible. Por favor intente más tarde.");
    }
}

