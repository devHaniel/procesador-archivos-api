package com.procesador.model;

import java.util.ArrayList;
import java.util.List;

public class ResultadoProcesamiento {
    private String[] encabezado;
    private List<String[]> filasValidas = new ArrayList<>();
    private List<FilaError> filasError = new ArrayList<>();

    public String[] getEncabezado() { return encabezado; }
    public void setEncabezado(String[] encabezado) { this.encabezado = encabezado; }

    public List<String[]> getFilasValidas() { return filasValidas; }
    public void addFilaValida(String[] fila) { filasValidas.add(fila); }

    public List<FilaError> getFilasError() { return filasError; }
    public void addFilaError(FilaError error) { filasError.add(error); }

    public int getTotalFilas() { return filasValidas.size() + filasError.size(); }
    public int getFilasValidasCount() { return filasValidas.size(); }
    public int getFilasInvalidasCount() { return filasError.size(); }

    public List<String[]> getVistaPrevia() {
        int limite = Math.min(filasValidas.size(), 5);
        return filasValidas.subList(0, limite);
    }
}
