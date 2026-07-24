package com.procesador.service;

import java.io.IOException;
import java.io.Reader;
import java.util.List;

import org.springframework.stereotype.Service;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.procesador.model.ColumnConfig;
import com.procesador.model.FilaError;
import com.procesador.model.ResultadoProcesamiento;
import com.procesador.model.ValidationResult;
import com.procesador.validation.IValidation;

@Service
public class ProcesadorService {

    public ResultadoProcesamiento procesar(Reader reader, List<ColumnConfig> columnConfigs) {
        ResultadoProcesamiento resultado = new ResultadoProcesamiento();

        try (CSVReader csvReader = new CSVReader(reader)) {
            String[] encabezado = csvReader.readNext();
            if (encabezado == null) {
                throw new RuntimeException("El archivo CSV está vacío o no tiene encabezado.");
            }
            resultado.setEncabezado(encabezado);

            String[] fila;
            while ((fila = csvReader.readNext()) != null) {
                ValidationResult validation = validarFila(fila, columnConfigs);
                if (validation.isValid()) {
                    resultado.addFilaValida(fila);
                } else {
                    resultado.addFilaError(new FilaError(fila, validation.getErrors()));
                }
            }
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException("Error al leer el archivo CSV", e);
        }

        return resultado;
    }

    private ValidationResult validarFila(String[] fila, List<ColumnConfig> configs) {
        ValidationResult result = new ValidationResult();

        for (ColumnConfig config : configs) {
            int idx = config.getColumnIndex();
            if (idx < 0 || idx >= fila.length) continue;

            String valor = fila[idx];
            IValidation validator = config.getValidator();
            if (validator == null) continue;

            ValidationResult r = validator.validate(valor, config);
            if (!r.isValid()) {
                result.addErrors(r.getErrors());
            }
        }

        return result;
    }
}
