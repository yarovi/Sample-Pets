package com.example.demo.adapters.thirdparty.mapper;

import com.example.demo.adapters.thirdparty.dto.PetDto;
import com.example.demo.adapters.thirdparty.dto.PetResponseDto;
import com.example.demo.adapters.thirdparty.dto.PetCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper de MapStruct para convertir PetDto (respuesta completa del servicio externo)
 * en PetResponseDto (respuesta simplificada para la API REST).
 */
@Mapper(componentModel = "spring")
public interface PetMapper {
    PetResponseDto petDtoToPetResponseDto(PetDto petDto);

    @Mapping(target="tags", ignore=true)
    PetDto petCreateRequestToPetDto(PetCreateRequest req);
}

