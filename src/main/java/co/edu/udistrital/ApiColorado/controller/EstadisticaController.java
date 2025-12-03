package co.edu.udistrital.ApiColorado.controller;

import co.edu.udistrital.ApiColorado.model.ConteoResultado;
import co.edu.udistrital.ApiColorado.service.ConteoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")
@Tag(name = "4. Estadísticas")
public class EstadisticaController {
    private final ConteoService service;
    public EstadisticaController(ConteoService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<ConteoResultado> estadisticas() {
        return ResponseEntity.ok(service.analizarTextos());
    }
}