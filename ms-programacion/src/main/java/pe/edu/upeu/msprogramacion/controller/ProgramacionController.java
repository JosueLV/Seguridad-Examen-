package pe.edu.upeu.msprogramacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.msprogramacion.dto.ProgramacionRequest;
import pe.edu.upeu.msprogramacion.dto.ProgramacionResponse;
import pe.edu.upeu.msprogramacion.service.IProgramacionService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/programaciones")
public class ProgramacionController {

    private final IProgramacionService programacionService;

    @Autowired
    public ProgramacionController(IProgramacionService programacionService) {
        this.programacionService = programacionService;
    }

    // 1. Listar todas las programaciones
    @GetMapping
    public ResponseEntity<List<ProgramacionResponse>> listar() {
        return ResponseEntity.ok(programacionService.listar());
    }

    // 2. Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProgramacionResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(programacionService.buscarPorId(id));
    }

    // 3. Crear una nueva programación
    @PostMapping
    public ResponseEntity<ProgramacionResponse> crear(@RequestBody ProgramacionRequest request) throws Exception {
        ProgramacionResponse response = programacionService.crear(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 4. Actualizar una programación existente
    @PutMapping("/{id}")
    public ResponseEntity<ProgramacionResponse> actualizar(
            @PathVariable Long id,
            @RequestBody ProgramacionRequest request) {
        return ResponseEntity.ok(programacionService.actualizar(id, request));
    }

    // 5. Eliminar una programación
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        programacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // 6. Buscar por ID del Bus
    @GetMapping("/bus/{idBus}")
    public ResponseEntity<List<ProgramacionResponse>> buscarPorIdBus(@PathVariable String idBus) {
        return ResponseEntity.ok(programacionService.buscarPorIdBus(idBus));
    }

    // 7. Buscar por fecha exacta
    // Ejemplo de uso: /api/programaciones/fecha?fecha=2023-10-25
    @GetMapping("/fecha")
    public ResponseEntity<List<ProgramacionResponse>> buscarPorFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(programacionService.buscarPorFecha(fecha));
    }

    // 8. Buscar por rango de fechas
    // Ejemplo de uso: /api/programaciones/rango?inicio=2023-10-01&fin=2023-10-31
    @GetMapping("/rango")
    public ResponseEntity<List<ProgramacionResponse>> buscarPorRangoFechas(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return ResponseEntity.ok(programacionService.buscarPorRangoFechas(fechaInicio, fechaFin));
    }
}
