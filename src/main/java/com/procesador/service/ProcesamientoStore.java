package com.procesador.service;

import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.procesador.model.ResultadoProcesamiento;

@Service
public class ProcesamientoStore {
    private final ConcurrentHashMap<String, ResultadoProcesamiento> almacen = new ConcurrentHashMap<>();

    public String guardar(ResultadoProcesamiento resultado) {
        String id = java.util.UUID.randomUUID().toString();
        almacen.put(id, resultado);
        return id;
    }

    public ResultadoProcesamiento obtener(String id) {
        return almacen.get(id);
    }
}
