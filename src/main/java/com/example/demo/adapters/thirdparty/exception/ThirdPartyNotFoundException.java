package com.example.demo.adapters.thirdparty.exception;

/**
 * Excepción lanzada cuando el servicio externo indica que la entidad no existe (404 / "Pet not found").
 */
public class ThirdPartyNotFoundException extends RuntimeException {


    private final int code;
    private final String type;


    public ThirdPartyNotFoundException(
            int code,
            String type,
            String message
    ) {

        super(message);

        this.code = code;
        this.type = type;
    }


    public int getCode() {
        return code;
    }


    public String getType() {
        return type;
    }
}

