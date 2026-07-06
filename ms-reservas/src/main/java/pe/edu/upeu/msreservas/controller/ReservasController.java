package pe.edu.upeu.msreservas.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.msreservas.dto.ReservasRequest;
import pe.edu.upeu.msreservas.dto.ReservasResponse;
import pe.edu.upeu.msreservas.service.ReservasService;

import java.util.List;

@RestController
@RequestMapping("/api/reservas") // Esta será la ruta base en Postman
public class ReservasController {

    private final ReservasService reservasService;

    public ReservasController(ReservasService reservasService) {
        this.reservasService = reservasService;
    }

    @GetMapping
    public ResponseEntity<List<ReservasResponse>> listar() {
        return ResponseEntity.ok(reservasService.listar());
    }

    @GetMapping("/{nroReser}")
    public ResponseEntity<ReservasResponse> buscarPorId(@PathVariable String nroReser) {
        return ResponseEntity.ok(reservasService.buscarPorId(nroReser));
    }

    // Nota: Le agregamos "/cliente/" a la ruta para que no choque con la búsqueda por número de reserva
    @GetMapping("/cliente/{idCli}")
    public ResponseEntity<List<ReservasResponse>> buscarPorIdCli(@PathVariable Long idCli) {
        return ResponseEntity.ok(reservasService.buscarPorIdCli(idCli));
    }

    @PostMapping
    public ResponseEntity<ReservasResponse> crear(@Valid @RequestBody ReservasRequest request) {
        return new ResponseEntity<>(reservasService.crear(request), HttpStatus.CREATED);
    }

    @PutMapping("/{nroReser}")
    public ResponseEntity<ReservasResponse> actualizar(@PathVariable String nroReser, @Valid @RequestBody ReservasRequest request) {
        return ResponseEntity.ok(reservasService.actualizar(nroReser, request));
    }

    @DeleteMapping("/{nroReser}")
    public ResponseEntity<Void> eliminar(@PathVariable String nroReser) {
        reservasService.eliminar(nroReser);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/info-externa/{id}")
    public ResponseEntity<String> obtenerInformacionAdicional(@PathVariable Long id) {
        return ResponseEntity.ok(reservasService.obtenerInformacionAdicional(id));
    }
}