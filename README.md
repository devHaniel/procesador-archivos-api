# Procesador de Archivos CSV

API REST para validar y procesar archivos CSV con reglas configurables por columna.

## Endpoints

### 1. Subir archivo

```
POST /api/subir
```

- Body: `form-data` con key `file` (tipo File)
- Respuesta: `{ "id": "uuid-del-archivo" }`

### 2. Procesar

```
POST /api/procesar/{id}
```

- `{id}`: UUID obtenido del paso 1
- Body: JSON con configuración de columnas

```json
{
  "configuracion": [
    {
      "name": "Nombre",
      "columnIndex": 0,
      "type": "STRING",
      "required": true
    },
    {
      "name": "Edad",
      "columnIndex": 1,
      "type": "INTEGER",
      "min": 18,
      "max": 99
    },
    {
      "name": "Email",
      "columnIndex": 2,
      "type": "EMAIL"
    }
  ]
}
```

### 3. Descargar resultado

```
GET /api/procesar/{resultadoId}/descargar
```

- `{resultadoId}`: UUID devuelto en la respuesta del paso 2
- Descarga un CSV con las filas válidas

## Tipos de columna soportados

| Tipo | Validaciones |
|------|-------------|
| STRING | required, minLength, maxLength, regex |
| INTEGER | required, min, max |
| DECIMAL | minDecimal, maxDecimal |
| EMAIL | Formato de email |
| DATE | dateFormat |
| PHONE | Formato de teléfono |
| BOOLEAN | Valor booleano |

## Ejemplo de uso

```bash
# Subir archivo
curl -X POST http://localhost:8080/api/subir \
  -F "file=@test.csv"

# Procesar (reemplazar {id} con el UUID obtenido)
curl -X POST http://localhost:8080/api/procesar/{id} \
  -H "Content-Type: application/json" \
  -d '{"configuracion": [{"name":"Nombre","columnIndex":0,"type":"STRING","required":true}]}'

# Descargar resultado (reemplazar {resultadoId})
curl -X GET http://localhost:8080/api/procesar/{resultadoId}/descargar \
  -o resultado.csv
```

## Compilar y ejecutar

```bash
./mvnw spring-boot:run
```