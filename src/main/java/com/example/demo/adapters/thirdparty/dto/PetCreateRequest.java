package com.example.demo.adapters.thirdparty.dto;

import java.util.List;

/**
 * DTO de entrada local para crear mascota.
 */
public record PetCreateRequest(Long id, String name, List<String> photoUrls, String status) {}

