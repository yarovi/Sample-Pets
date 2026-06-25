package com.example.demo.adapters.thirdparty.dto;

/**
 * DTO de respuesta simplificada para la API REST.
 * Solo expone id, name y status.
 */
public record PetResponseDto(Long id, String name, String status) {}

