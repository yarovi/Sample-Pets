package com.example.demo.adapters.thirdparty.dto;

/**
 * DTO para mapear la respuesta de error del servicio externo.
 */
public record ThirdPartyErrorDto(int code, String type, String message) {}

