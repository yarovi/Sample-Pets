package com.example.demo.adapters.thirdparty.impl;

import com.example.demo.adapters.thirdparty.ThirdPartyClient;
import com.example.demo.adapters.thirdparty.dto.PetDto;
import com.example.demo.adapters.thirdparty.feign.PetstoreFeignClient;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Adaptador que delega en el cliente Feign.
 */
@Component
public class ThirdPartyClientFeign implements ThirdPartyClient {

    private final PetstoreFeignClient feignClient;

    public ThirdPartyClientFeign(PetstoreFeignClient feignClient) {
        this.feignClient = feignClient;
    }

    @Override
    public PetDto getPetById(Long id) {
        return feignClient.getPetById(id);
    }

    @Override
    public PetDto createPet(PetDto pet) {
        return feignClient.createPet(pet);
    }
}

