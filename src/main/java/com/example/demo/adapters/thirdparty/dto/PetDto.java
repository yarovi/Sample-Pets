package com.example.demo.adapters.thirdparty.dto;

import java.util.List;

/**
 * DTO para representar la respuesta del petstore (como record para inmutabilidad y concisión).
 */
public record PetDto(Long id, String name, List<String> photoUrls, List<Tag> tags, String status) {

    public static record Tag(Long id, String name) {}
}

