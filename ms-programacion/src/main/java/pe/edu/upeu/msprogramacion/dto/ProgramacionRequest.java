package pe.edu.upeu.msprogramacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

public class ProgramacionRequest {

    @NotBlank(message = "El ID del bus es obligatorio")
    @Size(max = 5, message = "El ID del bus no debe exceder 5 caracteres")
    private String idBus;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "La hora es obligatoria")
    private LocalTime hora;

    public ProgramacionRequest() {
    }

    public ProgramacionRequest(String idBus, LocalDate fecha, LocalTime hora) {
        this.idBus = idBus;
        this.fecha = fecha;
        this.hora = hora;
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
