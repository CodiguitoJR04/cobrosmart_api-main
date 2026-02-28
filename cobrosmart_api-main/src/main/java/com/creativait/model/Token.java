package com.creativait.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Token {
    private int id;
    private String token;
    private TipoToken tipo_token = TipoToken.BEAER;
    private boolean revocado;
    private boolean expirado;
    private int id_usuario;

    public enum TipoToken {
        BEAER
    }
}

