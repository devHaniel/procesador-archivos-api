package com.procesador.service;

import java.io.ByteArrayOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.stereotype.Service;

import com.opencsv.CSVWriter;

@Service
public class ArchivoService {

    public void escribir(String ruta, String[] encabezado, List<String[]> filas) {
        Path archivoOriginal = Paths.get(ruta);

        String nombreArchivo = archivoOriginal
                .getFileName()
                .toString()
                .replace(".csv", "");

        Path archivoSalida = archivoOriginal
            .getParent()
            .resolve(nombreArchivo + "_procesado.csv");

        try (CSVWriter writer = new CSVWriter(new FileWriter(archivoSalida.toFile()),
                CSVWriter.DEFAULT_SEPARATOR,
                CSVWriter.NO_QUOTE_CHARACTER,
                CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                CSVWriter.DEFAULT_LINE_END)) {

            writer.writeNext(encabezado);
            writer.writeAll(filas);

        } catch (IOException e) {
            throw new RuntimeException("Error al escribir el archivo de salida", e);
        }
    }

    public byte[] escribirEnBytes(String[] encabezado, List<String[]> filas) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try (CSVWriter writer = new CSVWriter(new OutputStreamWriter(baos),
                CSVWriter.DEFAULT_SEPARATOR,
                CSVWriter.NO_QUOTE_CHARACTER,
                CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                CSVWriter.DEFAULT_LINE_END)) {

            writer.writeNext(encabezado);
            writer.writeAll(filas);

        } catch (IOException e) {
            throw new RuntimeException("Error al generar el archivo CSV", e);
        }

        return baos.toByteArray();
    }
}
