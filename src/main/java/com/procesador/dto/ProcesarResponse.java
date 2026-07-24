package com.procesador.dto;

import java.util.List;

import com.procesador.model.FilaError;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProcesarResponse {
    private String id;
    private String[] encabezado;
    private int totalFilas;
    private int filasValidas;
    private int filasInvalidas;
    private List<String[]> vistaPrevia;
    private List<FilaError> errores;

    // public String getId() { return id; }
    // public void setId(String id) { this.id = id; }

    // public String[] getEncabezado() { return encabezado; }
    // public void setEncabezado(String[] encabezado) { this.encabezado = encabezado; }

    // public int getTotalFilas() { return totalFilas; }
    // public void setTotalFilas(int totalFilas) { this.totalFilas = totalFilas; }

    // public int getFilasValidas() { return filasValidas; }
    // public void setFilasValidas(int filasValidas) { this.filasValidas = filasValidas; }

    // public int getFilasInvalidas() { return filasInvalidas; }
    // public void setFilasInvalidas(int filasInvalidas) { this.filasInvalidas = filasInvalidas; }

    // public List<String[]> getVistaPrevia() { return vistaPrevia; }
    // public void setVistaPrevia(List<String[]> vistaPrevia) { this.vistaPrevia = vistaPrevia; }

    // public List<FilaError> getErrores() { return errores; }
    // public void setErrores(List<FilaError> errores) { this.errores = errores; }
}
