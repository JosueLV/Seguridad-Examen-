package pe.edu.upeu.msprogramacion.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ProgramacionResponse {

    private Long id;
    private String idBus;
    private LocalDate fecha;
    private LocalTime hora;

    public ProgramacionResponse() {
    }

    public ProgramacionResponse(Long id, String idBus, LocalDate fecha, LocalTime hora) {
        this.id = id;
        this.idBus = idBus;
        this.fecha = fecha;
        this.hora = hora;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdBus() {
        return idBus;
    }

    public void setIdBus(String idBus) {
        this.idBus = idBus;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
}