package co.edu.udistrital.ApiColorado.controller;

import co.edu.udistrital.ApiColorado.model.Texto;
import co.edu.udistrital.ApiColorado.service.TextoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/textos")
@Tag(name = "2. Recepción de Textos", description = "Gestión de los documentos para el análisis")
public class TextoController {

    private final TextoService textoService;

    public TextoController(TextoService textoService) {
        this.textoService = textoService;
    }

    @Operation(summary = "Recibe y guarda un nuevo texto para el análisis.")
    @PostMapping
    public ResponseEntity<List<Texto>> agregarTexto(@RequestBody Texto nuevoTexto) {
        List<Texto> textosActualizados = textoService.agregarTexto(nuevoTexto);
        return ResponseEntity.ok(textosActualizados);
    }

    @Operation(summary = "Obtiene la lista de todos los textos cargados.")
    @GetMapping
    public ResponseEntity<List<Texto>> obtenerTodos() {
        return ResponseEntity.ok(textoService.obtenerTodos());
    }
}