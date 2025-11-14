package cr.ac.una.serviciotareas.controller;

import cr.ac.una.serviciotareas.dto.ClimaRequest;
import cr.ac.una.serviciotareas.entity.Clima;
import cr.ac.una.serviciotareas.service.ClimaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clima")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClimaController {
    private final ClimaService climaService;
    @GetMapping
    public ResponseEntity<List<Clima>> obtenerClimas() {
        return ResponseEntity.ok(climaService.obtenerClimas());
    }
    @PostMapping
    public ResponseEntity<Clima> crearClima(@RequestBody ClimaRequest request) {return ResponseEntity.ok(climaService.crearClima(request));}
    @PutMapping("/{id}")
    public ResponseEntity<Clima> actualizarClima(@PathVariable Long id,@RequestBody ClimaRequest request) {
        return ResponseEntity.ok(climaService.actualizarClima(id, request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarClima(@PathVariable Long id) {
        climaService.eliminarClima(id);
        return ResponseEntity.noContent().build();
    }
}