package com.example.demo.adapters.thirdparty;

import com.example.demo.adapters.thirdparty.dto.PetDto;

/**
 * Cliente de ejemplo para APIs de terceros. Implementa la comunicación hacia servicios externos.
 */
public interface ThirdPartyClient {
    /**
     * Recupera una mascota por id.
     */
    PetDto getPetById(Long id);
    
    /**
     * Crea o actualiza una mascota en el servicio externo.
     */
    PetDto createPet(PetDto pet);
}

