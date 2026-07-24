package com.procesador.controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.procesador.dto.ProcesarRequest;
import com.procesador.dto.ProcesarResponse;
import com.procesador.model.ColumnConfig;
import com.procesador.model.ResultadoProcesamiento;
import com.procesador.service.ArchivoService;
import com.procesador.service.ProcesadorService;
import com.procesador.service.ProcesamientoStore;

@RestController
@RequestMapping("/api")
public class ProcesadorController {

    private final ProcesadorService procesadorService;
    private final ArchivoService archivoService;
    private final ProcesamientoStore store;
    private final ConcurrentHashMap<String, byte[]> archivosStore = new ConcurrentHashMap<>();

    public ProcesadorController(ProcesadorService procesadorService,
                                ArchivoService archivoService,
                                ProcesamientoStore store) {
        this.procesadorService = procesadorService;
        this.archivoService = archivoService;
        this.store = store;
    }

    @PostMapping("/subir")
    public ResponseEntity<Map<String, String>> subirArchivo(
            @RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        String id = java.util.UUID.randomUUID().toString();
        archivosStore.put(id, file.getBytes());

        return ResponseEntity.ok(Map.of("id", id));
    }

    @PostMapping("/procesar/{id}")
    public ResponseEntity<ProcesarResponse> procesar(
            @PathVariable String id,
            @RequestBody ProcesarRequest request) throws IOException {

        byte[] archivoBytes = archivosStore.get(id);
        if (archivoBytes == null) {
            return ResponseEntity.badRequest().build();
        }

        List<ColumnConfig> configs = request.getConfiguracion();

        ResultadoProcesamiento resultado = procesadorService.procesar(
                new InputStreamReader(new ByteArrayInputStream(archivoBytes)), configs);

        String resultadoId = store.guardar(resultado);

        ProcesarResponse response = new ProcesarResponse();
        
        response.builder()
            .id(resultadoId)
            .encabezado(resultado.getEncabezado())
            .totalFilas(resultado.getTotalFilas())
            .filasValidas(resultado.getFilasValidasCount())
            .filasInvalidas(resultado.getFilasInvalidasCount())
            .vistaPrevia(resultado.getVistaPrevia())
            .errores(resultado.getFilasError())
            .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/procesar/{id}/descargar")
    public ResponseEntity<ByteArrayResource> descargar(@PathVariable String id) {
        ResultadoProcesamiento resultado = store.obtener(id);
        if (resultado == null) {
            return ResponseEntity.notFound().build();
        }

        byte[] csv = archivoService.escribirEnBytes(
                resultado.getEncabezado(), resultado.getFilasValidas());

        ByteArrayResource resource = new ByteArrayResource(csv);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=procesado.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(resource);
    }
}