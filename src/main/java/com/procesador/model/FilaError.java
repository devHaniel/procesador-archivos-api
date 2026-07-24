package com.procesador.model;

import java.util.List;

public class FilaError {
    private final String[] fila;
    private final List<String> errores;

    public FilaError(String[] fila, List<String> errores) {
        this.fila = fila;
        this.errores = errores;
    }

    public String[] getFila() { return fila; }
    public List<String> getErrores() { return errores; }
}
