package com.gestionnominas.apierror;

import java.time.LocalDateTime;

public class ApiErrorResponse {

    private final String codigo;
    private final String mensaje;
    private final String timestamp;

    public ApiErrorResponse(String codigo, String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
        this.timestamp = LocalDateTime.now().toString();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
