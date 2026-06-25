package com.example.demo.adapters.thirdparty.dto;

/**
 * DTO de salida local después de crear mascota.
 */
public record PetCreateResponse(String transactionId, String dateCreated, String status, String name) {}


