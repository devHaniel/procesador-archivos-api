package com.procesador.dto;

import java.util.List;

import com.procesador.model.ColumnConfig;

public class ProcesarRequest {
    private List<ColumnConfig> configuracion;

    public List<ColumnConfig> getConfiguracion() { return configuracion; }
    public void setConfiguracion(List<ColumnConfig> configuracion) { this.configuracion = configuracion; }
}
