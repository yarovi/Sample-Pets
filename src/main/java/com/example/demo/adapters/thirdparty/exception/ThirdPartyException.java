package com.example.demo.adapters.thirdparty.exception;

/**
 * Excepción informativa lanzada cuando falla la comunicación con servicios externos.
 */
public class ThirdPartyException extends RuntimeException {


    public ThirdPartyException(String message) {
        super(message);
    }

}

