package co.edu.udistrital.ApiColorado.controller;

import co.edu.udistrital.ApiColorado.model.Palabra;
import co.edu.udistrital.ApiColorado.service.DiccionarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/diccionario")
@Tag(name = "1. Diccionario")
public class DiccionarioController {

    private final DiccionarioService diccionarioService; // Nombre de variable corregido

    public DiccionarioController(DiccionarioService diccionarioService) {
        this.diccionarioService = diccionarioService;
    }

    @PostMapping
    public ResponseEntity<List<Palabra>> agregar(@RequestBody Palabra p) {
        return ResponseEntity.ok(diccionarioService.agregarPalabra(p));
    }

    @GetMapping
    public ResponseEntity<List<Palabra>> listar() {
        // CORRECCIÓN: Usar el nombre del método que definimos en el servicio
        return ResponseEntity.ok(diccionarioService.obtenerTodos());
    }
}