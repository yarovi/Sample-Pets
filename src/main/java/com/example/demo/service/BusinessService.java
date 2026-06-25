package com.example.demo.service;

import com.example.demo.adapters.thirdparty.dto.PetDto;

/**
 * Interfaz de la capa de servicio de negocio.
 * Define operaciones de alto nivel que serán usadas por controllers.
 */
public interface BusinessService {
    /**
     * Recupera información de una mascota por id usando un adaptador a servicio externo.
     */
    PetDto getPetById(Long id);

    /**
     * Crea una mascota en el servicio externo y devuelve una respuesta local.
     */
    com.example.demo.adapters.thirdparty.dto.PetCreateResponse createPet(com.example.demo.adapters.thirdparty.dto.PetCreateRequest request);
}

