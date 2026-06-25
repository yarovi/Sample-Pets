package com.example.demo.adapters.thirdparty.feign;

import com.example.demo.adapters.thirdparty.dto.PetDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "petstore", url = "${thirdparty.petstore.base-url}", configuration = PetstoreFeignConfig.class)
public interface PetstoreFeignClient {

    @GetMapping("/pet/{petId}")
    PetDto getPetById(@PathVariable("petId") Long petId);

    @PostMapping("/pet")
    PetDto createPet(@RequestBody PetDto pet);
}

